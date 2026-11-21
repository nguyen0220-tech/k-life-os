package kr.ac.catholic.klifeos.adapter.in.web.timetable;

import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.TimetableDTO;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper.TimetableWebMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetAllTimetablesByUserIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetCurrentTimetableByUserIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TimetableResolver {
    private final GetCurrentTimetableByUserIdUseCase currentTimetableUseCase;
    private final GetAllTimetablesByUserIdUseCase timetablesByUserIdUseCase;

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public List<TimetableDTO> timetables(@AuthenticationPrincipal Long userId) {
        return timetablesByUserIdUseCase.execute(userId).stream()
                .map(TimetableWebMapper::toTimetableDTO)
                .toList();
    }

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public TimetableDTO currentTimetable(@AuthenticationPrincipal Long userId) {
        return currentTimetableUseCase.execute(userId)
                .map(TimetableWebMapper::toTimetableDTO)
                .orElse(null);
    }
}
