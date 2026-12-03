package kr.ac.catholic.klifeos.adapter.in.web.manager;

import kr.ac.catholic.klifeos.adapter.in.web.manager.dto.AdminDashboard;
import kr.ac.catholic.klifeos.adapter.in.web.manager.mapper.AdminDashboardWebMapper;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.GetAdminDashboardByDaysUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class AdminDashboardResolver {
    private final GetAdminDashboardByDaysUseCase getAdminDashboardByDaysUseCase;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @QueryMapping(name = "adminDashboard")
    public AdminDashboard adminDashboard(@Argument int days) {
        return AdminDashboardWebMapper.toAdminDashboard(
                getAdminDashboardByDaysUseCase.execute(days)
        );
    }
}
