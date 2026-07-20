package kr.ac.catholic.klifeos.core.domain.constant;

import lombok.Getter;

@Getter
public enum Visa {
    D_4_1("한국어연수"),
    D_4_2("외국어연수"),
    D_2_1("전문학사과정"),
    D_2_2("학사과정"),
    D_2_3("석사과정"),
    D_2_4("박사과정"),
    D_2_5("연구과정"),
    D_2_6("교환학생"),
    D_2_7("일·학습 연계 유학"),
    OTHER("기타");

    private final String korName;

    Visa(String korName) {
        this.korName = korName;
    }


}
