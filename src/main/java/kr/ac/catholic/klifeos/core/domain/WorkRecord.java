package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkRecord {
    private static final int MINUTES_PER_HOUR = 60;
    private static final int MINUTES_PER_DAY = 24 * MINUTES_PER_HOUR;

    // night time 1: 00:00 - 06:00
    private static final int NIGHT_SHIFT_1_START = 0;
    private static final int NIGHT_SHIFT_1_END = 6 * MINUTES_PER_HOUR;

    // night time 2: 22:00 - 06:00  (30:00)
    private static final int NIGHT_SHIFT_2_START = 22 * MINUTES_PER_HOUR;
    private static final int NIGHT_SHIFT_2_END = 30 * MINUTES_PER_HOUR;

    //field
    private Long id;
    private WorkingContract contract;

    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workingDay;

    private Integer breakTimeMinutes;
    private Integer overtimeMinutes;

    private String note;

    private long totalMinutes;
    private long normalMinutes;
    private long nightMinutes;

    public void createNewRecord(LocalTime startTime, LocalTime endTime, LocalDate workingDay,
                                Integer breakTimeMinutes, Integer overtimeMinutes, String note) {

        this.startTime = startTime;
        this.endTime = endTime;
        this.workingDay = workingDay;
        this.breakTimeMinutes = breakTimeMinutes;
        this.overtimeMinutes = overtimeMinutes;
        this.note = note;
    }

    public void setWorkTimeDetails() {
        // 1. Quy đổi thời gian ra phút
        long startMin = (long) this.startTime.getHour() * MINUTES_PER_HOUR + this.startTime.getMinute();
        long endMin = (long) this.endTime.getHour() * MINUTES_PER_HOUR + this.endTime.getMinute();

        // 2. Xử lý ca làm vắt qua ngày hôm sau
        if (endMin <= startMin) {
            endMin += MINUTES_PER_DAY;
        }

        // 3. Tính tổng thời gian ca làm (chưa tính overtime)
        long shiftMinutes = endMin - startMin;

        // 4. Tính toán phân bổ giờ làm đêm
        long calculatedNightMinutes = getOverlap(startMin, endMin, NIGHT_SHIFT_1_START, NIGHT_SHIFT_1_END)
                + getOverlap(startMin, endMin, NIGHT_SHIFT_2_START, NIGHT_SHIFT_2_END);

        long safeOvertime = (this.overtimeMinutes != null) ? this.overtimeMinutes : 0;

        this.nightMinutes = calculatedNightMinutes;
        this.normalMinutes = shiftMinutes - calculatedNightMinutes;
        this.totalMinutes = shiftMinutes + safeOvertime;
    }

    private long getOverlap(long start1, long end1, long start2, long end2) {
        long overlapStart = Math.max(start1, start2);
        long overlapEnd = Math.min(end1, end2);
        return Math.max(0, overlapEnd - overlapStart);
    }
}