package kr.ac.catholic.klifeos.core.feature.manager.service;

import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.AdminDashboardResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.DailySignupsResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.SignupSummaryResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.VisaDistributionResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.GetAdminDashboardByDaysUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.AdminDashboardPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetAdminDashboardByDaysService implements GetAdminDashboardByDaysUseCase {
    private static final int MAX_DAYS = 14;
    private static final int MIN_DAYS = 1;
    private static final BigDecimal ONE_HUNDRED = new BigDecimal(100);
    private static final int RATE_SCALE = 2;

    private final Clock clock;
    private final AdminDashboardPort adminDashboardPort;

    @Override
    public AdminDashboardResult execute(int days) {
        validateDays(days);

        LocalDate today = LocalDate.now(clock);
        LocalDateTime start = today.minusDays(days - 1L).atStartOfDay();
        LocalDateTime endExclusive = today.plusDays(1).atStartOfDay();
        LocalDateTime todayStart = today.atStartOfDay();

        SignupSummaryResult summary =
                adminDashboardPort.getSignupSummary(start, endExclusive, todayStart);
        long oauth2Signups =
                adminDashboardPort.getOauth2SignupsByRange(start, endExclusive);
        List<DailySignupsResult> dailySignups = fillMissingDays(
                adminDashboardPort.getDailySignups(start, endExclusive),
                start.toLocalDate(),
                endExclusive.toLocalDate()

        );
        List<VisaDistributionResult> visaDistribution =
                adminDashboardPort.getVisaDistribution(start, endExclusive);

        applyVisaRates(visaDistribution);

        return new AdminDashboardResult(summary, oauth2Signups, dailySignups, visaDistribution);
    }

    private void validateDays(int days) {
        if (days < MIN_DAYS || days > MAX_DAYS) {
            throw new IllegalArgumentException("조회범위를 벗어났습니다.");
        }
    }

    private List<DailySignupsResult> fillMissingDays(
            List<DailySignupsResult> dailySignups,
            LocalDate start,
            LocalDate endInclusive) {

        Map<LocalDate, Long> countByDate = dailySignups.stream()
                .collect(Collectors.toMap(
                        DailySignupsResult::getDate,
                        DailySignupsResult::getCount,
                        Long::sum));            // phòng trường hợp trùng ngày

        return start.datesUntil(endInclusive)
                .map(date ->
                        new DailySignupsResult(date, countByDate.getOrDefault(date, 0L)))
                .toList();
    }

    private void applyVisaRates(List<VisaDistributionResult> results) {
        long total = results.stream()
                .mapToLong(VisaDistributionResult::getCount)
                .sum();

        results.forEach(r -> r.setRate(
                total == 0
                        ? BigDecimal.ZERO
                        : BigDecimal.valueOf(r.getCount())
                        .multiply(ONE_HUNDRED)
                        .divide(BigDecimal.valueOf(total), RATE_SCALE, RoundingMode.HALF_UP)));
    }
}
