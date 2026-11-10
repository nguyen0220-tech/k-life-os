package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import jakarta.persistence.*;
import kr.ac.catholic.klifeos.core.domain.constant.CourseType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Table(name = "course")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "timetable_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private TimetableJpaEntity timetable;

    @Column(nullable = false)
    private String courseName;

    @Column(nullable = false)
    private int credits;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CourseType type;

}
