package com.eght.releasechecker.model;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class JiraIssue {
    private String key;
    private Map<String, Object> fields;

    public String getSummary() {
        return fields != null ? (String) fields.get("summary") : null;
    }

    public String getStatus() {
        if (fields != null && fields.get("status") != null) {
            @SuppressWarnings("unchecked")
            Map<String, Object> status = (Map<String, Object>) fields.get("status");
            return (String) status.get("name");
        }
        return null;
    }

    public List<String> getFixVersions() {
        if (fields != null && fields.get("fixVersions") != null) {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> versions = (List<Map<String, Object>>) fields.get("fixVersions");
            return versions.stream()
                    .map(v -> (String) v.get("name"))
                    .toList();
        }
        return List.of();
    }
}
