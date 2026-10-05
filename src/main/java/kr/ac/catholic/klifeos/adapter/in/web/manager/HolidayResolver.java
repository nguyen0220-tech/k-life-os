package kr.ac.catholic.klifeos.adapter.in.web.manager;

import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.HolidayResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.GetMonthlyHolidaysUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.YearMonth;
import java.util.Set;

@Controller
@RequiredArgsConstructor
public class HolidayResolver {
    private final GetMonthlyHolidaysUseCase getMonthlyHolidaysUseCase;

    @QueryMapping
    public Set<HolidayResult> holidays(@Argument YearMonth yearMonth) {
        return getMonthlyHolidaysUseCase.execute(yearMonth);
    }
}
