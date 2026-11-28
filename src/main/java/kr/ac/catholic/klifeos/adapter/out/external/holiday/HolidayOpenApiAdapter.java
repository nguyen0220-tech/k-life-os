package kr.ac.catholic.klifeos.adapter.out.external.holiday;

import kr.ac.catholic.klifeos.adapter.out.persistence.manager.data.HolidayJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.manager.data.SDataHolidayRepository;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.HolidayPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Component
public class HolidayOpenApiAdapter implements HolidayPort {
    private final String BASE_URL;
    private final String SERVICE_KEY;
    private final RestClient restClient;
    private final SDataHolidayRepository holidayRepository;

    public HolidayOpenApiAdapter(@Value("${data.go.kr.base-url}") String baseUrl,
                                 @Value("${data.go.kr.service_api_key}") String serviceApiKey,
                                 SDataHolidayRepository holidayRepository) {
        this.BASE_URL = baseUrl;
        this.SERVICE_KEY = serviceApiKey;
        this.restClient = RestClient.create();
        this.holidayRepository = holidayRepository;
    }

    @Override
    public List<Holiday> getHolidays(Year year) {
        URI uri = UriComponentsBuilder.fromUriString(BASE_URL)
                .queryParam("ServiceKey", SERVICE_KEY)
                .queryParam("solYear", year)
                .queryParam("pageNo", 1)
                .queryParam("numOfRows", 50)
                .queryParam("_type", "json")
                .build(true)
                .toUri();

        try {
            HolidayOpenApiResponse response = restClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(HolidayOpenApiResponse.class);

            if (response == null) {
                return List.of();
            }
            List<HolidayOpenApiResponse.HolidayItem> items = response.getResponse().getBody().getItems().getItem();
            return items.stream()
                    .map(this::toDomain)
                    .toList();
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        return List.of();
    }

    @Transactional
    @Override
    public void removeOldData(LocalDate firstYear, LocalDate lastYear) {
        holidayRepository.customDelete(firstYear, lastYear);
    }

    @Override
    public void saveAll(List<Holiday> newData) {
        List<HolidayJpaEntity> entities = newData.stream()
                .map(this::toEntity)
                .toList();

        holidayRepository.saveAll(entities);
    }

    @Cacheable(value = "holidays", key = "#year")
    @Override
    public Set<Holiday> getHolidaysByYear(Year year) {
        LocalDate firstDate = year.atDay(1);
        LocalDate lastDate = year.atDay(year.length());
        return holidayRepository.findAllDates(firstDate, lastDate)
                .stream().map(this::toDomain)
                .collect(Collectors.toSet());
    }

    private Holiday toDomain(HolidayOpenApiResponse.HolidayItem item) {
        return new Holiday(
                item.getDateName(),
                item.getIsHoliday().equals("Y"),
                convertToLocalDate(item.getLocdate()),
                item.getSeq());
    }

    private Holiday toDomain(HolidayJpaEntity entity) {
        Holiday domain = new Holiday();
        domain.setId(entity.getId());
        domain.setDateName(entity.getDateName());
        domain.setDate(entity.getDate());
        domain.setSeq(entity.getSeq());
        domain.setHoliday(entity.isHoliday());
        return domain;
    }

    private LocalDate convertToLocalDate(int locDate) {
        String dateStr = String.valueOf(locDate);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

        return LocalDate.parse(dateStr, formatter);
    }

    private HolidayJpaEntity toEntity(Holiday domain) {
        HolidayJpaEntity entity = new HolidayJpaEntity();
        entity.setDateName(domain.getDateName());
        entity.setHoliday(domain.isHoliday());
        entity.setDate(domain.getDate());
        entity.setSeq(domain.getSeq());

        return entity;
    }
}
