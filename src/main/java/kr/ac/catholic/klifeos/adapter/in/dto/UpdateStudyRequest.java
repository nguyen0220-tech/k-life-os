package kr.ac.catholic.klifeos.adapter.in.dto;

import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UpdateStudyRequest {
    private TopikLevel topikLevel;
    private LocalDate topikExpire;
    private Float gpa;
}
