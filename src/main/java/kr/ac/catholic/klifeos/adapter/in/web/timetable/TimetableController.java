package kr.ac.catholic.klifeos.adapter.in.web.timetable;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.TimetableRequest;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper.TimetableWebMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.CreateTimetableUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.DeleteTimetableByIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/timetable")
public class TimetableController {
    private final CreateTimetableUseCase createTimetableUseCase;
    private final DeleteTimetableByIdUseCase deleteTimetableByIdUseCase;

    @PostMapping
    public ApiResponse<Void> createTimetable(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid TimetableRequest request
    ) {
        createTimetableUseCase.execute(userId, TimetableWebMapper.toTimetableCommand(request));
        return ApiResponse.success();
    }

    @DeleteMapping("{timetableId}")
    public ApiResponse<String> deleteTimetable(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long timetableId) {

        String result = deleteTimetableByIdUseCase.execute(userId, timetableId);
        return ApiResponse.success(result);
    }
}
