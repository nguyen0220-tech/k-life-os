package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.CalculateSalaryCommand;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CalculateSalaryUseCase;

import java.math.BigDecimal;

public class CalculateSalaryUseCaseImpl implements CalculateSalaryUseCase {

    @Override
    public BigDecimal execute(CalculateSalaryCommand command) {
        return null;
    }
}
