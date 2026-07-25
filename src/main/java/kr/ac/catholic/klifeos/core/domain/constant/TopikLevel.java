package kr.ac.catholic.klifeos.core.domain.constant;

import lombok.Getter;

@Getter
public enum TopikLevel {
    LEVEL_1(1),
    LEVEL_2(2),
    LEVEL_3(3),
    LEVEL_4(4),
    LEVEL_5(5),
    LEVEL_6(6),
    UNKNOW(0);

    private final int value;

    TopikLevel(int value) {
        this.value = value;
    }
}
