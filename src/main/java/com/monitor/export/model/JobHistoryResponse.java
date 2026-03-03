package com.monitor.export.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class JobHistoryResponse {

    @JsonProperty("items")
    private List<JobHistoryItem> items;

    public List<JobHistoryItem> getItems() {
        return items;
    }

    public void setItems(List<JobHistoryItem> items) {
        this.items = items;
    }
}
