package com.monitor.export.rest;

import com.monitor.export.config.ConfigLoader;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class RestUrlBuilder {

    private static final String BASE_PATH =
            "/rest/V1.0/list/JobHistory/bySearch";

    public static String buildJobHistoryUrl() {

        String host = ConfigLoader.get("api.host");
        String port = ConfigLoader.get("api.port");

        if (host == null || port == null) {
            throw new IllegalStateException("Host or port missing in config.properties");
        }

        String queryParam = encode(
                "JobHistory.JobType equals \"ExportSeries\""
        );

        String fieldsParam = encode(
                "JobHistory.CurrentState,JobHistory.GroupKey1," +
                "JobHistory.Progress,JobHistory.ScheduledAt"
        );

        return String.format(
                "http://%s:%s%s?query=%s&fields=%s&pageSize=-1",
                host,
                port,
                BASE_PATH,
                queryParam,
                fieldsParam
        );
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
