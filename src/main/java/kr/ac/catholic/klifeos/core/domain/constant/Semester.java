package kr.ac.catholic.klifeos.core.domain.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Semester {
    FIRST("1 학기"),
    SECOND("2 학기");

    private final String kor;
}
