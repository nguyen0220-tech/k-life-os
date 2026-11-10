package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SDataCourseRepository extends JpaRepository<CourseJpaEntity, Long> {
}
