package kr.ac.catholic.klifeos.adapter.in.web.timetable.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import kr.ac.catholic.klifeos.core.domain.constant.CourseType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseRequest {

    @NotBlank(message = "과목명은 필수 입력 항목입니다.")
    private String courseName;

    @NotNull(message = "학점은 필수 입력 항목입니다.")
    @Min(value = 0, message = "학점은 0 이상이어야 합니다.")
    @Max(value = 10, message = "학점은 10 이하여야 합니다.")
    private Integer credits;

    @NotNull(message = "수업 유형은 필수 입력 항목입니다.")
    private CourseType type;

    @NotEmpty(message = "수업 시간은 필수 입력 항목입니다.")
    @Valid
    private List<CourseTimeRequest> courseTimes;
}
