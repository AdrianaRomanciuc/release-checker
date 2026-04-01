package com.eght.releasechecker.service;

import com.eght.releasechecker.model.ConfluencePage;
import com.eght.releasechecker.model.JiraIssue;
import com.eght.releasechecker.model.ReleaseResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ReleaseStatusService {

    private final JiraService jiraService;
    private final ConfluenceService confluenceService;

    public Mono<ReleaseResult> checkReleaseStatus(String ticketKey) {
        return jiraService.getIssue(ticketKey)
                .flatMap(jiraIssue -> {
                    ReleaseResult result = new ReleaseResult();
                    result.setTicketKey(jiraIssue.getKey());
                    result.setSummary(jiraIssue.getSummary());
                    result.setStatus(jiraIssue.getStatus());
                    result.setFixVersions(jiraIssue.getFixVersions());

                    return confluenceService.searchReleasePages(ticketKey)
                            .map(pageResponse -> {
                                if (pageResponse.getResults() != null && !pageResponse.getResults().isEmpty()) {
                                    for (ConfluencePage page : pageResponse.getResults()) {
                                        result.getConfluencePages().add(page.getTitle());

                                        // Extract release info from page content
                                        String content = page.getStorageValue();
                                        if (content != null && content.toLowerCase().contains("production")) {
                                            result.setReleasedToProduction(true);

                                            // Try to extract release version and date
                                            Pattern versionPattern = Pattern.compile("(?i)version[:\\s]+([\\d.]+)");
                                            Matcher versionMatcher = versionPattern.matcher(content);
                                            if (versionMatcher.find()) {
                                                result.setReleaseVersion(versionMatcher.group(1));
                                            }

                                            Pattern datePattern = Pattern.compile("(?i)(?:released?|deployed?)[:\\s]+([\\d]{4}-[\\d]{2}-[\\d]{2})");
                                            Matcher dateMatcher = datePattern.matcher(content);
                                            if (dateMatcher.find()) {
                                                result.setReleaseDate(dateMatcher.group(1));
                                            }
                                        }
                                    }
                                } else {
                                    result.setReleasedToProduction(false);
                                }
                                return result;
                            });
                })
                .onErrorResume(error -> {
                    ReleaseResult errorResult = new ReleaseResult();
                    errorResult.setTicketKey(ticketKey);
                    errorResult.setErrorMessage("Error fetching data: " + error.getMessage());
                    return Mono.just(errorResult);
                });
    }
}
