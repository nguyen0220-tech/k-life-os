package kr.ac.catholic.klifeos.core.usecase.parttime;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.enums.ProgramType;
import kr.ac.catholic.klifeos.core.exception.UnsupportedStrategyException;
import kr.ac.catholic.klifeos.core.usecase.parttime.port.in.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.usecase.parttime.strategy.CalculateAllowedWorkingHoursHandler;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class CalculateAllowedWorkingHoursUseCaseImpl implements CalculateAllowedWorkingHoursUseCase {
    private final Map<ProgramType, CalculateAllowedWorkingHoursHandler> handlerMap;

    private static final Map<Visa, ProgramType> programTypeMap = Map.of(
            Visa.D_4_1, ProgramType.LANGUAGE,
            Visa.D_4_2, ProgramType.LANGUAGE,

            Visa.D_2_1, ProgramType.ASSOCIATE,

            Visa.D_2_2, ProgramType.BACHELOR,
            Visa.D_2_6, ProgramType.BACHELOR,
            Visa.D_2_7, ProgramType.BACHELOR,

            Visa.D_2_3, ProgramType.MASTER,
            Visa.D_2_4, ProgramType.MASTER,
            Visa.D_2_5, ProgramType.MASTER
    );

    public CalculateAllowedWorkingHoursUseCaseImpl(List<CalculateAllowedWorkingHoursHandler> handlers) {
        this.handlerMap = handlers.stream()
                .collect(Collectors.toMap(
                        CalculateAllowedWorkingHoursHandler::getProgramType,
                        handler -> handler
                ));
    }

    @Override
    public int execute(CalculateWorkingHoursCommand command) {
        ProgramType type = Optional.ofNullable(programTypeMap.get(command.getVisa()))
                .orElse(ProgramType.UNKNOWN);

        CalculateAllowedWorkingHoursHandler handler = handlerMap.get(type);
        if (handler == null) {
            throw new UnsupportedStrategyException("지원하지 않는 프로그램입니다");
        }

        return handler.calculateAllowedHours(command);
    }
}
