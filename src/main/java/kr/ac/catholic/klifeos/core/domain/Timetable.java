package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.Semester;
import kr.ac.catholic.klifeos.core.exception.AlreadyExistsException;
import kr.ac.catholic.klifeos.core.exception.TimetablePeriodOverlapException;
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

    public boolean setOngoingByDate(LocalDate startDate, LocalDate endDate) {
        LocalDate now = LocalDate.now();
        return now.isAfter(startDate) && now.isBefore(endDate);
    }

    public void validateNewTimetable(
            Year inputYear,
            Semester inputSemester,
            LocalDate inputStartDate,
            LocalDate inputEndDate
    ) {
        validateExistingByYearAndSemester(inputYear, inputSemester);
        validateOverlapping(inputStartDate, inputEndDate);
        validateSemesterOrder(inputYear, inputSemester, inputStartDate);
    }

    private void validateExistingByYearAndSemester(Year inputYear, Semester inputSemester) {
        if (inputYear.equals(this.year) &&
                inputSemester.equals(this.semester)) {
            throw new AlreadyExistsException(
                    "해당 연도와 학기의 시간표가 이미 존재합니다."
            );
        }
    }

    private void validateOverlapping(LocalDate inputStartDate, LocalDate inputEndDate) {
        if (!inputStartDate.isAfter(this.endDate) &&
                !inputEndDate.isBefore(this.startDate)) {
            throw new TimetablePeriodOverlapException(
                    "해당 기간에 이미 등록된 시간표가 존재합니다."
            );
        }
    }

    private void validateSemesterOrder(
            Year inputYear,
            Semester inputSemester,
            LocalDate inputStartDate) {
        if (!inputYear.equals(this.year)) {
            return;
        }

        int inputValue = inputSemester.getValue();
        int existingValue = this.semester.getValue();

        if (inputValue > existingValue &&
                !inputStartDate.isAfter(this.endDate)) {
            throw new IllegalArgumentException(
                    "2학기는 1학기 종료일 이후에 시작해야 합니다."
            );
        }

        if (inputValue < existingValue &&
                !this.startDate.isAfter(inputStartDate)) {
            throw new IllegalArgumentException(
                    "1학기는 2학기 시작일 이전에 시작해야 합니다."
            );
        }
    }
}
