package kr.ac.catholic.klifeos.core.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class FindPasswordLimit {
    private int oneDayAttempts;
    private LocalDateTime issueAt;
}
