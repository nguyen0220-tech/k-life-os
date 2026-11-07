package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import jakarta.persistence.*;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
import kr.ac.catholic.klifeos.core.domain.constant.Semester;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Year;


@Table(
        name = "timetable",
        indexes = @Index(columnList = "user_id"),
        uniqueConstraints = @UniqueConstraint(
                name = "uk_timetable_user_year_semester",
                columnNames = {"user_id", "year", "semester"}
        ),
        check = @CheckConstraint(
                name = "chk_timetable_date",
                constraint = "start_date < end_date"
        )
)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TimetableJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserJpaEntity user;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private Year year;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Semester semester;
}
