package com.eght.releasechecker.model;

import lombok.Data;
import java.util.List;

@Data
public class ConfluencePageResponse {
    private List<ConfluencePage> results;
}
