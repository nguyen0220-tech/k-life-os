package kr.ac.catholic.klifeos.adapter.in.web.manager;

import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.GetYearlyHolidayUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.UpdateYearlyHolidayToDatabaseUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Year;
import java.util.List;

@RestController
@RequestMapping("open-api/holiday")
@RequiredArgsConstructor
public class HolidayOpenApiController {
    private final GetYearlyHolidayUseCase getYearlyHolidayUseCase;
    private final UpdateYearlyHolidayToDatabaseUseCase updateYearlyHolidayToDatabaseUseCase;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping
    public ApiResponse<List<Holiday>> getHolidayItems(@RequestParam Year year) {
        List<Holiday> holidays = getYearlyHolidayUseCase.execute(year);

        return ApiResponse.success("데이터", holidays);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public ApiResponse<String> updateYearlyHolidays(@RequestParam Year year) {
        String response = updateYearlyHolidayToDatabaseUseCase.execute(year);
        return ApiResponse.success(response);
    }
}
