package kr.ac.catholic.klifeos.adapter.out.persistence.manager;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataOAuth2AccountRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataUserRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.manager.mapper.AdminDashboardMapper;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.DailySignupsResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.SignupSummaryResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.VisaDistributionResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.AdminDashboardPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AdminDashboardAdapter implements AdminDashboardPort {
    private final SDataUserRepository userRepository;
    private final SDataOAuth2AccountRepository oAuth2AccountRepository;

    @Override
    public SignupSummaryResult getSignupSummary(LocalDateTime from, LocalDateTime to, LocalDateTime todayStart) {
        return AdminDashboardMapper.toSignupsSummaryResult(
                userRepository.findSignupSummaryProjection(from, to, todayStart));
    }

    @Override
    public List<DailySignupsResult> getDailySignups(LocalDateTime from, LocalDateTime to) {
        return userRepository.findDailyCountProjection(from, to)
                .stream()
                .map(AdminDashboardMapper::toDailySignupsResult)
                .toList();
    }

    @Override
    public List<VisaDistributionResult> getVisaDistribution(LocalDateTime from, LocalDateTime to) {
        return userRepository.findVisaDistributionProjection(from, to)
                .stream()
                .map(AdminDashboardMapper::toVisaDistributionResult)
                .toList();
    }

    @Override
    public long getOauth2SignupsByRange(LocalDateTime from, LocalDateTime to) {
        return oAuth2AccountRepository.countByCreatedAtRange(from, to);
    }
}
