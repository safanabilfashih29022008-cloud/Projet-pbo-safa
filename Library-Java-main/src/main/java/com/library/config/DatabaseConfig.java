package com.library.config;

public final class DatabaseConfig {

    public static final String URL = "jdbc:mysql://localhost:3306/library_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "";
    public static final double DEFAULT_FINE_PER_DAY = 2000.0;

    private DatabaseConfig() {
    }
}