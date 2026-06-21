package com.library.service;

import com.library.dao.DashboardDao;
import com.library.model.DashboardStats;
import java.sql.SQLException;

public class DashboardService {

    private final DashboardDao dashboardDao = new DashboardDao();

    public DashboardStats loadStats() throws SQLException {
        return dashboardDao.getStats();
    }
}