package kr.ac.catholic.klifeos.core.domain.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PayType {
    HOURLY("시급"),
    DAILY("일급"),
    MONTHLY("월급");

    private final String description;
}
