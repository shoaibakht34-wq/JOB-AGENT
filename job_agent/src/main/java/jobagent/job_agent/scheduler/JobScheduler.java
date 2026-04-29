package jobagent.job_agent.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import jobagent.job_agent.service.JobFetcherService;
import jobagent.job_agent.service.MatchingService;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JobScheduler {

    private final JobFetcherService jobFetcherService;
    private final MatchingService matchingService;

    @Scheduled(fixedRate = 600000)
    public void fullPipeline() {

        System.out.println(" Running full pipeline...");

        jobFetcherService.fetchJobs();  
        matchingService.matchJobs();     

        System.out.println(" Pipeline completed");
    }
}