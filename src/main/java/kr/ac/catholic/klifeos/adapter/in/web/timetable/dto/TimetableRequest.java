package kr.ac.catholic.klifeos.adapter.in.web.timetable.dto;

import jakarta.validation.constraints.NotNull;
import kr.ac.catholic.klifeos.core.domain.constant.Semester;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Year;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TimetableRequest {
    @NotNull(message = "시간표 시작일은 필수 입력 항목입니다.")
    private LocalDate startDay;

    @NotNull(message = "시간표 종료일은 필수 입력 항목입니다.")
    private LocalDate endDay;

    @NotNull(message = "학년도는 필수 입력 항목입니다.")
    private Year year;

    @NotNull(message = "학기는 필수 입력 항목입니다.")
    private Semester semester;
}