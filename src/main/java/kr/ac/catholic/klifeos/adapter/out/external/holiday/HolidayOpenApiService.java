package kr.ac.catholic.klifeos.adapter.out.external.holiday;

import kr.ac.catholic.klifeos.adapter.in.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class HolidayOpenApiService {
    private final String BASE_URL;
    private final String SERVICE_KEY;

    private final RestClient restClient;

    public HolidayOpenApiService(@Value("${data.go.kr.base-url}") String baseUrl,
                                 @Value("${data.go.kr.service_api_key}") String serviceApiKey) {
        this.BASE_URL = baseUrl;
        this.SERVICE_KEY = serviceApiKey;
        this.restClient = RestClient.create();
    }

    public ApiResponse<List<Holiday>> getHolidaysByYear(String year) {
        URI uri = UriComponentsBuilder.fromUriString(BASE_URL)
                .queryParam("ServiceKey", SERVICE_KEY)
                .queryParam("solYear", year)
                .queryParam("pageNo", 1)
                .queryParam("numOfRows", 50)
                .queryParam("_type", "json")
                .build(true)
                .toUri();

        HolidayOpenApiResponse response = restClient.get()
                .uri(uri)
                .retrieve()
                .body(HolidayOpenApiResponse.class);

        if (response == null ||
                response.getResponse() == null ||
                response.getResponse().getBody() == null ||
                response.getResponse().getBody().getItems() == null ||
                response.getResponse().getBody().getItems().getItem() == null) {

            return ApiResponse.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(), HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                    "데이터를 불러오지 못했습니다");
        }

        List<Holiday> holidays = response.getResponse().getBody().getItems().getItem().stream()
                .map(item -> new Holiday(
                        item.getDateName(),
                        item.getIsHoliday().equals("Y"),
                        convertToLocalDate(item.getLocdate()),
                        item.getSeq()))
                .toList();

        return ApiResponse.success("데이터", holidays);
    }

    private LocalDate convertToLocalDate(int locDate) {
        String dateStr = String.valueOf(locDate);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

        return LocalDate.parse(dateStr, formatter);
    }
}
