package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.exception.UnauthorizedException;
import kr.ac.catholic.klifeos.core.feature.timetable.mapper.TimetableDomainMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetAllTimetablesByUserIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class GetAllTimetablesByUserIdService implements GetAllTimetablesByUserIdUseCase {
    private final TimetablePort timetablePort;

    @Override
    public List<TimetableResult> execute(Long userId) {
        if (userId == null) {
            throw new UnauthorizedException("");
        }
        
        List<Timetable> timetables = timetablePort.getAllTimetablesByUserId(userId);
        if (timetables.isEmpty()) {
            return List.of();
        }

        return timetables.stream()
                .map(TimetableDomainMapper::toTimetableResult)
                .toList();

    }
}
