package kr.ac.catholic.klifeos.core.feature.profile.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
public class UpdateVisaCommand {
    private Visa visa;
    private LocalDate visaExpire;
}
