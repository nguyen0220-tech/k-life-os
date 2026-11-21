package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

public interface DeleteCourseByIdUseCase {
    String execute(Long userId, Long courseId);
}
