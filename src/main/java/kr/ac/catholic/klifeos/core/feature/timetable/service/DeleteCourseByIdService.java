package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Course;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.DeleteCourseByIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CoursePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class DeleteCourseByIdService implements DeleteCourseByIdUseCase {
    private final CoursePort coursePort;

    @Override
    public String execute(Long userId, Long courseId) {
        Course course = coursePort.getCourseById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!(userId.equals(course.getTimetable().getUser().getId()))) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }

        coursePort.deleteCourseById(courseId);

        return "수업이 삭제되었습니다";
    }
}
