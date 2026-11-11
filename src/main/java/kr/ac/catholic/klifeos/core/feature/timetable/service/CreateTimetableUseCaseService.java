package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.exception.ConcurrentOperationException;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.TimetableCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.CreateTimetableUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetableLockPort;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class CreateTimetableUseCaseService
        implements CreateTimetableUseCase {

    private final TimetableLockPort timetableLockPort;
    private final TimetablePort timetablePort;
    private final UserPort userPort;

    @Override
    public void execute(Long userId, TimetableCommand command) {

        boolean acquired = false;

        try {
            acquired = timetableLockPort.tryLock(userId);

            if (!acquired) {
                throw new ConcurrentOperationException(
                        "요청이 처리 중입니다. 잠시 후 다시 시도해주세요."
                );
            }

            List<Timetable> existingTimetables =
                    timetablePort.getAllTimetablesByUserId(userId);

            for (Timetable existing : existingTimetables) {
                existing.validateNewTimetable(
                        command.getYear(),
                        command.getSemester(),
                        command.getStartDay(),
                        command.getEndDay()
                );
            }

            Timetable timetable = new Timetable();

            timetable.updateInfo(
                    userPort.getReferenceById(userId),
                    command.getStartDay(),
                    command.getEndDay(),
                    command.getYear(),
                    command.getSemester()
            );

            timetablePort.save(timetable);

        } finally {
            if (acquired) {
                timetableLockPort.unlock(userId);
            }
        }
    }
}
