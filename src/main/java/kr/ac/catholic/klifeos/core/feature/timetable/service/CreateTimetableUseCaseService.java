package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.exception.AlreadyExistsException;
import kr.ac.catholic.klifeos.core.exception.TimetablePeriodOverlapException;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.TimetableCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.CreateTimetableUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class CreateTimetableUseCaseService implements CreateTimetableUseCase {

    private final TimetablePort timetablePort;
    private final UserPort userPort;

    @Override
    public void execute(Long userId, TimetableCommand command) {

        if (timetablePort.existByUserIdAndYearAndSemester(
                userId, command.getYear(), command.getSemester())) {
            throw new AlreadyExistsException("해당 연도와 학기의 시간표가 이미 존재합니다.");
        }

        if (timetablePort.existsOverlappingPeriod(
                userId, command.getStartDay(), command.getEndDay())) {
            throw new TimetablePeriodOverlapException(
                    "해당 기간에 이미 등록된 시간표가 존재합니다."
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
    }
}