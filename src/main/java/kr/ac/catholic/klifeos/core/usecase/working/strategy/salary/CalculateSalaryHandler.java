package kr.ac.catholic.klifeos.core.usecase.working.strategy.salary;

import kr.ac.catholic.klifeos.core.command.CalculateSalaryCommand;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;

import java.math.BigDecimal;

public interface CalculateSalaryHandler {
    PayCycle getPayCycle();

    BigDecimal calculator(CalculateSalaryCommand command);
}
