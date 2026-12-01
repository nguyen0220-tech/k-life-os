package kr.ac.catholic.klifeos.core.feature.working.port.in.command;

import lombok.Getter;

@Getter
public enum WorkTimeStatus {

    NORMAL("현재 근무시간은 허용 범위 내에 있습니다."),
    LIMIT_REACHED("허용된 근무시간에 도달했습니다."),
    LIMIT_EXCEEDED("허용된 근무시간을 초과했습니다."),
    NOT_AVAILABLE("정보가 없습니다");

    private final String message;

    WorkTimeStatus(String message) {
        this.message = message;
    }
}