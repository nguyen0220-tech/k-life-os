package kr.ac.catholic.klifeos.adapter.out.persistence.manager.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Table(
        name = "holidays",
        indexes = @Index(columnList = "date"),
        uniqueConstraints = @UniqueConstraint(columnNames = {"date_name", "date"})
)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HolidayJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String dateName;

    @Column(nullable = false)
    private boolean isHoliday;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private int seq;
}
