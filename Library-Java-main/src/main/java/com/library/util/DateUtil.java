package com.library.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class DateUtil {

    public static final DateTimeFormatter APP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private DateUtil() {
    }

    public static LocalDate parse(String value) {
        return LocalDate.parse(value, APP_FORMAT);
    }

    public static String format(LocalDate date) {
        return date == null ? "" : APP_FORMAT.format(date);
    }
}