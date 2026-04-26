package jobagent.job_agent.controller;

//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jobagent.job_agent.service.MatchingService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/match")
@RequiredArgsConstructor
public class MatchController {

    private final MatchingService service;

    @PostMapping
    public String runMatch() {
        service.matchJobs();
        return "Matching completed";
    }
}
