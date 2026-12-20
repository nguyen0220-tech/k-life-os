package kr.ac.catholic.klifeos.core.feature.analysis.mapper;

import kr.ac.catholic.klifeos.core.domain.CourseTime;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.CourseSession;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WorkShift;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WorkStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class ScheduleDayMapper {

    public static WorkShift toWorkShift(WorkRecord record, LocalDate today) {
        WorkShift workShift = new WorkShift();
        workShift.setId(record.getId());
        workShift.setContractId(record.getContract().getId());
        workShift.setWorkPlace(record.getContract().getWorkingPlace());

        LocalTime startTime = record.getStartTime();
        LocalTime endTime = record.getEndTime();

        workShift.setStartTime(startTime);
        workShift.setEndTime(endTime);
        workShift.setDurationMinutes(record.getTotalMinutes() + record.getOvertimeMinutes());
        workShift.setWorkingDay(record.getWorkingDay());
        workShift.setEndsNextDay(endTime.isBefore(startTime));

        LocalDate workDay = record.getWorkingDay();
        if (workDay.isBefore(today)) {
            workShift.setStatus(WorkStatus.COMPLETED);
        } else if (workDay.equals(today)) {
            workShift.setStatus(WorkStatus.TODAY);
        } else {
            workShift.setStatus(WorkStatus.PLANNED);
        }

        return workShift;
    }

    public static CourseSession toCourseSession(CourseTime courseTime) {
        return new CourseSession(
                courseTime.getCourse().getTimetable().getId(),
                courseTime.getCourse().getId(),
                courseTime.getCourse().getCourseName(),
                courseTime.getStartTime(),
                courseTime.getEndTime(),
                courseTime.getLocation(),
                courseTime.getCourse().getType()
        );
    }
}
