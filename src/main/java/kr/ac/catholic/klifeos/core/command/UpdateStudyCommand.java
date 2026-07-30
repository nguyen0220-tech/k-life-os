package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UpdateStudyCommand {
    private TopikLevel topikLeve;
    private LocalDate topikExpire;
    private Float gpa;
}
