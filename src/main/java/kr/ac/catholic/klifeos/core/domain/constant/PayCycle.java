package kr.ac.catholic.klifeos.core.domain.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PayCycle {
    DAILY("일당"),
    WEEKLY("주급"),
    MONTHLY("월급");

    private final String description;
}