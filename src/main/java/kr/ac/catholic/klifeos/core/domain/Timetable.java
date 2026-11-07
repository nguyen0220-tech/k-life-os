package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.Semester;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Year;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Timetable {
    private Long id;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;
    private Year year;
    private Semester semester;

    public void updateInfo(User user, LocalDate startDate, LocalDate endDate,
                           Year year, Semester semester) {
        this.setUser(user);
        setDate(startDate, endDate);
        this.setYear(year);
        this.setSemester(semester);
    }

    private void setDate(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("학기 시작일과 종료일은 필수 입력 항목입니다.");
        }

        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("학기 시작일은 종료일보다 늦을 수 없습니다.");
        }

        if (startDate.isEqual(endDate)) {
            throw new IllegalArgumentException("학기 기간은 최소 1일 이상이어야 합니다.");
        }

        this.startDate = startDate;
        this.endDate = endDate;
    }

    private boolean setOngoingByDate(LocalDate startDate, LocalDate endDate) {
        LocalDate now = LocalDate.now();
        return now.isAfter(startDate) && now.isBefore(endDate);
    }
}
