package com.eght.releasechecker.service;

import com.eght.releasechecker.model.JiraIssue;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class JiraService {

    private final WebClient jiraWebClient;

    @Value("${app.jira.base-url}")
    private String jiraBaseUrl;

    public Mono<JiraIssue> getIssue(String issueKey) {
        return jiraWebClient.get()
                .uri(jiraBaseUrl + "/rest/api/2/issue/{issueKey}?fields=summary,status,fixVersions", issueKey)
                .retrieve()
                .bodyToMono(JiraIssue.class);
    }
}
