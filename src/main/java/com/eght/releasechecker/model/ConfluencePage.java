package com.eght.releasechecker.model;

import lombok.Data;
import java.util.Map;

@Data
public class ConfluencePage {
    private String id;
    private String title;
    private Map<String, Object> body;

    public String getStorageValue() {
        if (body != null && body.get("storage") != null) {
            @SuppressWarnings("unchecked")
            Map<String, Object> storage = (Map<String, Object>) body.get("storage");
            return (String) storage.get("value");
        }
        return null;
    }
}
