package kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.AdminDashboardResult;

public interface GetAdminDashboardByDaysUseCase {
    AdminDashboardResult execute(int days);
}
