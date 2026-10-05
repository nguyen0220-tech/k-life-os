package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class DailyWorkingDTO implements WorkingTargetDTO {
    private PayType payType;
}
