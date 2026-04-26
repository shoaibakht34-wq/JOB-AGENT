package jobagent.job_agent.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import jobagent.job_agent.entity.Job;
import jobagent.job_agent.repository.JobRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobFetcherService {

    private final JobRepository jobRepo;

    @Scheduled(fixedRate = 60000)
    public void fetchJobs() {

        Job job = new Job();
        job.setTitle("Java Developer");
        job.setDescription("Spring Boot Microservices SQL");
        job.setSource("auto");

        if (!jobRepo.existsByTitleAndDescription(job.getTitle(), job.getDescription())) {
    jobRepo.save(job);
    System.out.println("New job added automatically");
} else {
    System.out.println("Duplicate job skipped");
}
    }
}
