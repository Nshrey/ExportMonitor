package com.monitor.export.util;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    // Matches: 2025-12-23T00:10:00:000+0100
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss:SSSZ");

    public static ZonedDateTime parseScheduledAt(String value) {
        return ZonedDateTime.parse(value, FORMATTER);
    }
}
