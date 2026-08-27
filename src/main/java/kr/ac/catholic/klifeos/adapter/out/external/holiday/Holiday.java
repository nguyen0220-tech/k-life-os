package kr.ac.catholic.klifeos.adapter.out.external.holiday;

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
    private String dateName;
    private boolean isHoliday;
    private LocalDate date;
    private int seq;
}
