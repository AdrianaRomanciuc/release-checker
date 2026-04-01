package com.eght.releasechecker.service;

import com.eght.releasechecker.model.ConfluencePageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ConfluenceService {

    private final WebClient jiraWebClient;

    @Value("${app.confluence.base-url}")
    private String confluenceBaseUrl;

    @Value("${app.confluence.integrations-parent-page-id}")
    private String integrationsParentPageId;

    public Mono<ConfluencePageResponse> searchReleasePages(String ticketKey) {
        String cql = String.format(
                "ancestor=%s AND title ~ \"%s\" AND type=page",
                integrationsParentPageId,
                ticketKey
        );

        return jiraWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host(confluenceBaseUrl.replace("https://", "").replace("http://", ""))
                        .path("/rest/api/content/search")
                        .queryParam("cql", cql)
                        .queryParam("expand", "body.storage")
                        .build())
                .retrieve()
                .bodyToMono(ConfluencePageResponse.class);
    }
}
