package kr.ac.catholic.klifeos.adapter.in.web.timetable;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.TimetableRequest;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper.TimetableWebMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.CreateTimetableUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("timetable")
public class TimetableController {
    private final CreateTimetableUseCase createTimetableUseCase;

    @PostMapping
    public ApiResponse<Void> createTimetable(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid TimetableRequest request
    ) {
        createTimetableUseCase.execute(userId, TimetableWebMapper.toTimetableCommand(request));
        return ApiResponse.success();
    }

}
