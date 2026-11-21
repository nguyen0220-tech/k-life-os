package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.exception.UnauthorizedException;
import kr.ac.catholic.klifeos.core.feature.timetable.mapper.TimetableDomainMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetCurrentTimetableByUserIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Optional;

@UseCase
@RequiredArgsConstructor
public class GetCurrentTimetableByUserIdService implements GetCurrentTimetableByUserIdUseCase {

    private final TimetablePort timetablePort;

    @Override
    public Optional<TimetableResult> execute(Long userId) {
        if (userId == null) {
            throw new UnauthorizedException("");
        }
        
        LocalDate now = LocalDate.now(ZoneId.of("Asia/Seoul"));
        return timetablePort.getCurrentTimetable(userId, now)
                .map(TimetableDomainMapper::toTimetableResult);
    }
}