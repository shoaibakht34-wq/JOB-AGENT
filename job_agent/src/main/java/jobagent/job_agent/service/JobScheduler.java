package jobagent.job_agent.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobScheduler {

    private final MatchingService matchingService;

    
    @Scheduled(fixedRate = 60000)
    public void runJobMatching() {
        System.out.println("Running auto job matching...");
        matchingService.matchJobs();
    }
}
