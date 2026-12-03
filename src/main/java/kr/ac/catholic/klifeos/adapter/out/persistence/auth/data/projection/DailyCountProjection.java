package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection;

import java.time.LocalDate;

public interface DailyCountProjection {
    LocalDate getDate();

    long getCount();
}
