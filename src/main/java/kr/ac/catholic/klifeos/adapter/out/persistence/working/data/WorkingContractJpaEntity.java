package kr.ac.catholic.klifeos.adapter.out.persistence.working.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.Set;

@Table(
        name = "working_contract",
        indexes = {@Index(columnList = "user_id")}
)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingContractJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserJpaEntity user;

    @Column(nullable = false)
    private String workingPlace;

    private String note;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PayType payType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PayCycle payCycle;

    @Column(nullable = false)
    private boolean isEndOfMonthPay;
    private Integer payDayOfMonth;
    private DayOfWeek payDayOfWeek;

    @Column(nullable = false)
    private BigDecimal baseWage;

    @Column(nullable = false)
    @DecimalMin("100")
    private BigDecimal weekendRate;

    @Column(nullable = false)
    @DecimalMin("100")
    private BigDecimal holidayRate;

    @Column(nullable = false)
    @DecimalMin("100")
    private BigDecimal nightShiftRate;

    @Column(nullable = false)
    @DecimalMin("100")
    private BigDecimal overtimeRate;

    @Column(nullable = false)
    private boolean paidBreak;

    @Column(nullable = false)
    private boolean eligibleForWeeklyHolidayAllowance;

    @ElementCollection(fetch = FetchType.LAZY)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
            name = "juhyu_contractual_working_days",
            joinColumns = @JoinColumn(name = "working_contract_id")
    )
    @Column(name = "working_day")
    private Set<DayOfWeek> contractualWorkingDays;

    @Embedded
    private TaxPolicyEmbeddable taxPolicy;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
