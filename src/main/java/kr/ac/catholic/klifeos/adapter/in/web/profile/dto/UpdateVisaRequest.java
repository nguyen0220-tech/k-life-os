package kr.ac.catholic.klifeos.adapter.in.web.profile.dto;

import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UpdateVisaRequest {
    private Visa visa;
    private LocalDate visaExpire;
}
