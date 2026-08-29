package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Holiday {
    private Long id;
    private String dateName;
    private boolean isHoliday;
    private LocalDate date;
    private int seq;

    public Holiday(String dateName, boolean isHoliday, LocalDate date, int seq) {
        this.dateName = dateName;
        this.isHoliday = isHoliday;
        this.date = date;
        this.seq = seq;
    }
}
