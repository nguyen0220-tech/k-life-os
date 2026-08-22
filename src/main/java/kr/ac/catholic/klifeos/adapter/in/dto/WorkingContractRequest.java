package kr.ac.catholic.klifeos.adapter.in.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.*;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "payCycle", // Trường dùng để phân loại JSON
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = DailyWorkingContractRequest.class, name = "DAILY"),
        @JsonSubTypes.Type(value = WeeklyWorkingContractRequest.class, name = "WEEKLY"),
        @JsonSubTypes.Type(value = MonthlyWorkingContractRequest.class, name = "MONTHLY")
})
public abstract class WorkingContractRequest {
    @NotBlank(message = "필수 항목")
    private String workingPlace;

    private String note;

    @NotNull(message = "필수 항목")
    @Digits(integer = 10, fraction = 2, message = "금액이 올바르지 않습니다")
    private BigDecimal baseWage;

    @NotNull(message = "필수 항목")
    private PayCycle payCycle;

    @NotNull(message = "필수 항목")
    private boolean paidBreak;

    @NotNull(message = "필수 항목")
    private boolean nationalPension;

    @NotNull(message = "필수 항목")
    private boolean healthInsurance;

    @NotNull(message = "필수 항목")
    private boolean employmentInsurance;

    @NotNull(message = "필수 항목")
    private boolean accidentInsurance;

    @NotNull(message = "필수 항목")
    private boolean hasIncomeTax;
    
    @NotNull(message = "필수 항목")
    private boolean hasLocalIncomeTax;

    @DecimalMin(value = "0", inclusive = false)
    @DecimalMax(value = "100")
    private BigDecimal manualEntry;
    private String manualEntryDesc;
}
