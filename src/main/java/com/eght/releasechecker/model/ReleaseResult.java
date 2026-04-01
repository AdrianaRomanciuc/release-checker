package com.eght.releasechecker.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReleaseResult {
    private String ticketKey;
    private String summary;
    private String status;
    private List<String> fixVersions = new ArrayList<>();
    private boolean releasedToProduction;
    private String releaseVersion;
    private String releaseDate;
    private List<String> confluencePages = new ArrayList<>();
    private String errorMessage;
}
