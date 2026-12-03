package kr.ac.catholic.klifeos.core.feature.manager.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DailySignupsResult {
    private LocalDate date;
    private long count;
}
