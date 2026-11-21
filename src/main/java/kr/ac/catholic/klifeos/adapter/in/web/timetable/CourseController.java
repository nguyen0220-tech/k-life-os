package kr.ac.catholic.klifeos.adapter.in.web.timetable;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.CourseRequest;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper.TimetableWebMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.AddCourseToTimetableUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.DeleteCourseByIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/timetables")
@RequiredArgsConstructor
public class CourseController {

    private final AddCourseToTimetableUseCase addCourseToTimetableUseCase;
    private final DeleteCourseByIdUseCase deleteCourseByIdUseCase;

    @PostMapping("/{timetableId}/courses")
    public ApiResponse<Void> addCourseToTimetable(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long timetableId,
            @RequestBody @Valid CourseRequest request) {

        addCourseToTimetableUseCase.execute(
                userId,
                timetableId,
                TimetableWebMapper.toCourseCommand(request)
        );

        return ApiResponse.success();
    }

    @DeleteMapping("/courses/{courseId}")
    public ApiResponse<String> deleteCourseById(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long courseId) {

        String response = deleteCourseByIdUseCase.execute(userId, courseId);

        return ApiResponse.success(response);
    }
}