package kr.ac.catholic.klifeos.core.feature.auth.port.in.command;

import lombok.Getter;

@Getter
public enum CheckExistingType {
    USERNAME("아이디"),
    EMAIL("이메일"),
    PHONE("전화번호");

    private final String displayMessage;

    CheckExistingType(String displayMessage) {
        this.displayMessage = displayMessage;
    }

}
