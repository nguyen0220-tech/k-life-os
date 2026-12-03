package kr.ac.catholic.klifeos.adapter.in.web.manager.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DailySignups {
    private LocalDate date;
    private long count;
}
