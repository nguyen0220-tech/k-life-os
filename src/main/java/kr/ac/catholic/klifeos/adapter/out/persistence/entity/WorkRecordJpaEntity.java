package kr.ac.catholic.klifeos.adapter.out.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Table(
        name = "work_record",
        indexes = @Index(columnList = "working_contract_id")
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
    private WorkingContractJpaEntity contract;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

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
