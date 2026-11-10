package kr.ac.catholic.klifeos.core.domain.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Semester {
    FIRST(1, "1 학기"),
    SECOND(2, "2 학기");

    private final int value;
    private final String kor;
}