package com.eght.releasechecker.controller;

import com.eght.releasechecker.model.ReleaseResult;
import com.eght.releasechecker.service.ReleaseStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ReleaseController {

    private final ReleaseStatusService releaseStatusService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/check")
    public String checkPage() {
        return "index";
    }

    @PostMapping("/check")
    public String checkRelease(@RequestParam("tickets") String tickets, Model model) {
        String[] ticketArray = tickets.split("[,\\s]+");
        List<ReleaseResult> results = new ArrayList<>();

        for (String ticket : ticketArray) {
            String cleanTicket = ticket.trim().toUpperCase();
            if (!cleanTicket.isEmpty() &&
                (cleanTicket.startsWith("IS-") ||
                 cleanTicket.startsWith("IN-") ||
                 cleanTicket.startsWith("VCC-"))) {
                ReleaseResult result = releaseStatusService.checkReleaseStatus(cleanTicket).block();
                results.add(result);
            }
        }

        model.addAttribute("results", results);
        return "result";
    }
}
