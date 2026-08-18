package kr.ac.catholic.klifeos.core.domain;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkRecord {
    private Long id;
    private WorkingContract contract;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private Integer breakTimeMinutes;
    private Integer overtimeMinutes;

    private String note;
}