package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

public interface DeleteTimetableByIdUseCase {
    String execute(Long userId, Long timetableId);
}
