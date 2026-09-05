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

    // night time 2: 22:00 - 06:00 (30:00)
    private static final int NIGHT_SHIFT_2_START = 22 * MINUTES_PER_HOUR;
    private static final int NIGHT_SHIFT_2_END = 30 * MINUTES_PER_HOUR;

    private Long id;
    private WorkingContract contract;

    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workingDay;

    private LocalTime breakStartTime;
    private LocalTime breakEndTime;
    private Integer overtimeMinutes;
    private String note;

    // Mapping
    private long totalMinutes;
    private long normalMinutes;
    private long nightMinutes;
    private long breakNormalMinutes;
    private long breakNightMinutes;

    public void createNewRecord(LocalTime startTime, LocalTime endTime, LocalDate workingDay,
                                LocalTime breakStartTime, LocalTime breakEndTime,
                                Integer overtimeMinutes, String note) {

        this.startTime = startTime;
        this.endTime = endTime;
        this.workingDay = workingDay;
        // Validate và gán giờ nghỉ
        setBreakTime(breakStartTime, breakEndTime);
        this.overtimeMinutes = overtimeMinutes;
        this.note = note;
    }

    private void setBreakTime(LocalTime breakStartTime, LocalTime breakEndTime) {
        long startMin = toMinutes(this.startTime);
        long endMin = toMinutes(this.endTime, startMin);

        if (breakStartTime == null && breakEndTime == null) {
            this.breakStartTime = null;
            this.breakEndTime = null;
            return;
        }

        if (breakStartTime == null || breakEndTime == null) {
            throw new IllegalArgumentException("휴게시간이 있으면 시작 시간과 끝난 시간을 모두 입력해야 합니다");
        }

        long bStartMin = toMinutes(breakStartTime, startMin);
        long bEndMin = toMinutes(breakEndTime, bStartMin);

        if (bStartMin < startMin || bStartMin > endMin) {
            throw new IllegalArgumentException("휴게 시작 시간이 근무 시간 범위를 벗어났습니다");
        }

        if (bEndMin <= bStartMin || bEndMin > endMin) {
            throw new IllegalArgumentException("휴게 종료 시간이 근무 시간 범위를 벗어났거나 시작 시간보다 빠릅니다");
        }

        this.breakStartTime = breakStartTime;
        this.breakEndTime = breakEndTime;
    }

    public void setWorkTimeDetails() {
        long startMin = toMinutes(this.startTime);
        long endMin = toMinutes(this.endTime, startMin);

        // 1. Tính tổng giờ ca làm (Bao gồm cả nghỉ)
        long shiftTotal = endMin - startMin;
        long shiftNight = getOverlap(startMin, endMin, NIGHT_SHIFT_1_START, NIGHT_SHIFT_1_END)
                + getOverlap(startMin, endMin, NIGHT_SHIFT_2_START, NIGHT_SHIFT_2_END);

        // 2. Tính tổng giờ nghỉ
        long breakTotal = 0;
        long breakNight = 0;
        long breakNormal = 0;

        if (this.breakStartTime != null && this.breakEndTime != null) {
            long bStartMin = toMinutes(this.breakStartTime, startMin);
            long bEndMin = toMinutes(this.breakEndTime, bStartMin);

            breakTotal = bEndMin - bStartMin;
            breakNight = getOverlap(bStartMin, bEndMin, NIGHT_SHIFT_1_START, NIGHT_SHIFT_1_END)
                    + getOverlap(bStartMin, bEndMin, NIGHT_SHIFT_2_START, NIGHT_SHIFT_2_END);
            breakNormal = breakTotal - breakNight;
        }

        // Gán các trường giờ nghỉ chi tiết ra ngoài
        this.breakNightMinutes = breakNight;
        this.breakNormalMinutes = breakNormal;

        // 3. Khấu trừ và chốt kết quả (Không cộng overtime vào totalMinutes)
        // Tổng thời gian từ lúc bắt đầu đến kết thúc (có bao gồm nghỉ)
        this.totalMinutes = shiftTotal;

        // Giờ làm đêm thực tế (đã trừ nghỉ đêm)
        this.nightMinutes = Math.max(0, shiftNight - breakNight);

        // Giờ làm thường thực tế = (Tổng thời gian - Tổng nghỉ) - Giờ làm đêm thực tế
        long actualWorkMinutes = Math.max(0, shiftTotal - breakTotal);
        this.normalMinutes = actualWorkMinutes - this.nightMinutes;
    }

    // Chuyển LocalTime thành phút tuyệt đối trong ngày
    private long toMinutes(LocalTime time) {
        return (long) time.getHour() * MINUTES_PER_HOUR + time.getMinute();
    }

    // Chuyển LocalTime thành phút tuyến tính, có xử lý cộng thêm 24h nếu vắt qua đêm
    private long toMinutes(LocalTime time, long baseMin) {
        long min = toMinutes(time);
        if (min < baseMin) {
            min += MINUTES_PER_DAY; // Cộng thêm 1440 phút
        }
        return min;
    }

    // Tính thời gian giao nhau
    private long getOverlap(long start1, long end1, long start2, long end2) {
        long overlapStart = Math.max(start1, start2);
        long overlapEnd = Math.min(end1, end2);
        return Math.max(0, overlapEnd - overlapStart);
    }
}