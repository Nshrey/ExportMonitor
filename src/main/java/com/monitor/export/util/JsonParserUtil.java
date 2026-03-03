package com.monitor.export.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.monitor.export.model.JobHistory;
import com.monitor.export.model.JobHistoryApiResponse;
import com.monitor.export.model.JobHistoryRow;

import java.util.ArrayList;
import java.util.List;

public class JsonParserUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<JobHistory> parseJobHistory(String json) throws Exception {

        JobHistoryApiResponse response =
                mapper.readValue(json, JobHistoryApiResponse.class);

        List<JobHistory> result = new ArrayList<>();

        if (response.getRows() == null) {
            return result;
        }

        for (JobHistoryRow row : response.getRows()) {
            List<String> v = row.getValues();

            if (v == null || v.size() < 4) {
                continue;
            }

            JobHistory job = new JobHistory(
                    v.get(0),                 // CurrentState
                    v.get(1),                 // GroupKey1
                    Integer.parseInt(v.get(2)), // Progress
                    v.get(3)                  // ScheduledAt
            );

            result.add(job);
        }

        return result;
    }
}
