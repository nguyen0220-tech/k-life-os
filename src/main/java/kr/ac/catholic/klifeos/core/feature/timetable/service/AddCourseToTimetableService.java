package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Course;
import kr.ac.catholic.klifeos.core.domain.CourseTime;
import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.AlreadyExistsException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.CourseCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.CourseTimeCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.AddCourseToTimetableUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CoursePort;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CourseTimePort;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class AddCourseToTimetableService implements AddCourseToTimetableUseCase {
    private final TimetablePort timetablePort;
    private final CoursePort coursePort;
    private final CourseTimePort courseTimePort;

    @Override
    public void execute(Long userId, Long timetableId, CourseCommand command) {
        // rule 1: Kiểm tra các lịch mới với nhau
        validateNewCourseTimeNoOverlapping(command.getCourseTimes());

        Timetable timetable = timetablePort.getTimetableById(timetableId)
                .orElseThrow(() -> new ResourceNotFoundException("timetable not found"));

        if (!timetable.getUser().getId().equals(userId)) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }
        // Lấy lịch học hiện tại một lần
        List<CourseTime> existingCourseTimes =
                courseTimePort.getAllByTimetableId(timetableId);

        // rule 2: kiểm tra môn học mới đã tồn tại chưa?
        String norCourseName = normalizeToUpperCase(command.getCourseName());
        validateExistingCourseName(existingCourseTimes, norCourseName);

        // rule 3: Kiểm tra chồng chéo
        validateNoOverlapping(command.getCourseTimes(), existingCourseTimes);

        // 3. Lưu Course
        Course course = new Course();
        course.setTimetable(timetable);
        course.updateInfo(
                norCourseName,
                command.getCredits(),
                command.getType()
        );

        Course saveCourse = coursePort.save(course);

        // 4. Lưu CourseTime
        createCourseTime(command, saveCourse);

    }

    private void validateExistingCourseName(List<CourseTime> existingCourseTimes, String norCourseName) {
        Set<String> existingCourseNames = existingCourseTimes.stream()
                .map(CourseTime::getCourse)
                .map(Course::getCourseName)
                .collect(Collectors.toSet());

        System.out.println("course names: " + existingCourseNames);

        if (existingCourseNames.contains(norCourseName)) {
            throw new AlreadyExistsException(norCourseName + " 이미 등록되었습니다");
        }
    }


    private void validateNewCourseTimeNoOverlapping(List<CourseTimeCommand> newCourseTimes) {
        for (int i = 0; i < newCourseTimes.size(); i++) {
            for (int j = i + 1; j < newCourseTimes.size(); j++) {

                CourseTimeCommand first = newCourseTimes.get(i);
                CourseTimeCommand second = newCourseTimes.get(j);

                if (first.getDayOfWeek() == second.getDayOfWeek()
                        && isOverlapping(
                        first.getStartTime(),
                        first.getEndTime(),
                        second.getStartTime(),
                        second.getEndTime()
                )) {
                    throw new IllegalArgumentException(
                            "등록하려는 수업 시간끼리 중복됩니다."
                    );
                }
            }
        }
    }

    private void createCourseTime(CourseCommand command, Course saveCourse) {
        List<CourseTime> courseTimes = new ArrayList<>();

        for (CourseTimeCommand ctc : command.getCourseTimes()) {
            CourseTime courseTime = new CourseTime();
            courseTime.setCourse(saveCourse);
            courseTime.updateInfo(
                    ctc.getStartTime(),
                    ctc.getEndTime(),
                    ctc.getDayOfWeek(),
                    normalizeToUpperCase(ctc.getLocation()),
                    saveCourse.getType()
            );
            courseTimes.add(courseTime);
        }

        courseTimePort.saveAll(courseTimes);
    }

    private void validateNoOverlapping(
            List<CourseTimeCommand> newCourseTimes,
            List<CourseTime> existingCourseTimes
    ) {
        // Kiểm tra lịch mới với lịch đã tồn tại
        for (CourseTimeCommand newTime : newCourseTimes) {
            for (CourseTime existingTime : existingCourseTimes) {

                if (newTime.getDayOfWeek() == existingTime.getDayOfWeek()
                        && isOverlapping(
                        newTime.getStartTime(),
                        newTime.getEndTime(),
                        existingTime.getStartTime(),
                        existingTime.getEndTime()
                )) {
                    throw new IllegalArgumentException(
                            "이미 등록된 수업 시간과 중복됩니다."
                    );
                }
            }
        }
    }

    private boolean isOverlapping(
            LocalTime start1,
            LocalTime end1,
            LocalTime start2,
            LocalTime end2
    ) {
        return start1.isBefore(end2) && start2.isBefore(end1);
    }

    public String normalizeToUpperCase(String input) {
        return input.trim()
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
    }
}
