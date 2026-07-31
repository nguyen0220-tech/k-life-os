package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.enums.CheckExistingType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CheckExistingCommand {
    private CheckExistingType type;
    private String info;
}
