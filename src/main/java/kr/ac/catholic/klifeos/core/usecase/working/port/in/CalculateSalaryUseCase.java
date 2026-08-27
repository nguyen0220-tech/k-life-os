package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.CalculateSalaryCommand;

import java.math.BigDecimal;

public interface CalculateSalaryUseCase {
    BigDecimal execute(CalculateSalaryCommand command);
}
