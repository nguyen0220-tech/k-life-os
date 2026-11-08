package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.DeleteTimetableByIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class DeleteTimetableByIdUseCaseService implements DeleteTimetableByIdUseCase {
    private final TimetablePort timetablePort;

    @Override
    public String execute(Long userId, Long timetableId) {
        Timetable timetable = timetablePort.getTimetableById(timetableId)
                .orElseThrow(() -> new ResourceNotFoundException("Timetable not found"));

        if (!timetable.getUser().getId().equals(userId)) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }

        timetablePort.deleteTimetableById(timetableId);

        return "시간표가 삭제되었습니다";
    }
}
