package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.ApiResponse;
import kr.ac.catholic.klifeos.adapter.out.external.holiday.Holiday;
import kr.ac.catholic.klifeos.adapter.out.external.holiday.HolidayOpenApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("open-api/holiday")
@RequiredArgsConstructor
public class HolidayOpenApiController {

    private final HolidayOpenApiService holidayOpenApiService;

    @GetMapping
    public ApiResponse<List<Holiday>> getHolidayItems(@RequestParam String year) {
        return holidayOpenApiService.getHolidaysByYear(year);
    }
}
