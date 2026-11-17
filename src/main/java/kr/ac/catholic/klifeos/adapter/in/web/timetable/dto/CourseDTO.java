package kr.ac.catholic.klifeos.adapter.in.web.timetable.dto;

import jakarta.persistence.*;
import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.TimetableJpaEntity;
import kr.ac.catholic.klifeos.core.domain.constant.CourseType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseDTO {
    private Long id;
    private Long timetableId;
    private String courseName;
    private int credits;
    private CourseType type;
}
