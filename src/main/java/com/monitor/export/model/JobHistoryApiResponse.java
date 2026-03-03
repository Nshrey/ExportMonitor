package com.monitor.export.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class JobHistoryApiResponse {

    private List<JobHistoryRow> rows;

    public List<JobHistoryRow> getRows() {
        return rows;
    }

    public void setRows(List<JobHistoryRow> rows) {
        this.rows = rows;
    }
}
