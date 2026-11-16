package kr.ac.catholic.klifeos.adapter.in.web.timetable.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseTimeRequest {

    @NotNull(message = "수업 시작 시간은 필수 입력 항목입니다.")
    private LocalTime startTime;

    @NotNull(message = "수업 종료 시간은 필수 입력 항목입니다.")
    private LocalTime endTime;

    @NotNull(message = "수업 요일은 필수 입력 항목입니다.")
    private DayOfWeek dayOfWeek;

    private String location;
}
