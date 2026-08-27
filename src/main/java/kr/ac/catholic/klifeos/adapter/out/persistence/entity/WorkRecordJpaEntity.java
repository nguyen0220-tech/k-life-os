package kr.ac.catholic.klifeos.adapter.out.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.time.LocalTime;

@Table(
        name = "work_record",
        indexes = @Index(columnList = "working_contract_id"),
        uniqueConstraints = @UniqueConstraint(columnNames = {"working_contract_id", "working_day"})
)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkRecordJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "working_contract_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private WorkingContractJpaEntity contract;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @Column(nullable = false)
    private LocalDate workingDay;

    @Column(nullable = false)
    @Min(0)
    @Max(1000)
    private Integer breakTimeMinutes;

    @Min(0)
    @Max(1000)
    @Column(nullable = false)
    private Integer overtimeMinutes;

    private String note;
}
