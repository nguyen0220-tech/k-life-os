package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.timetable.mapper.TimetableDomainMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetCurrentTimetableByUserIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.ZoneId;

@UseCase
@RequiredArgsConstructor
public class GetCurrentTimetableByUserIdUseCaseService implements GetCurrentTimetableByUserIdUseCase {

    private final TimetablePort timetablePort;

    @Override
    public TimetableResult execute(Long userId) {
        LocalDate now = LocalDate.now(ZoneId.of("Asia/Seoul"));

        return timetablePort.getCurrentTimetable(userId, now)
                .map(TimetableDomainMapper::toTimetableResult)
                .orElseThrow(() -> new ResourceNotFoundException("Timetable not found for user id: " + userId));
    }
}