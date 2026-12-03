package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection;

public interface SignupSummaryProjection {
    long getTotalUsers();

    long getTodaySignups();

    long getPendingEmailVerificationCount();
}
