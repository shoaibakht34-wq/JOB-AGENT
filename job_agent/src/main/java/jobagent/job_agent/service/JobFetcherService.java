package jobagent.job_agent.service;

import java.util.List;
import java.util.Map;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import jobagent.job_agent.entity.Job;
import jobagent.job_agent.repository.JobRepository;
import lombok.RequiredArgsConstructor;

@Service
public class JobFetcherService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final JobRepository jobRepo;

    public JobFetcherService(JobRepository jobRepo) {
        this.jobRepo = jobRepo;
    }

    public void fetchJobs() {

        String url = "https://remotive.com/api/remote-jobs";

        Map response = restTemplate.getForObject(url, Map.class);
        List<Map<String, Object>> jobs = (List<Map<String, Object>>) response.get("jobs");

        for (Map<String, Object> j : jobs) {

            String title = j.get("title").toString();
            String description = j.get("description").toString();
            String source = "Remotive";

            if (!jobRepo.existsByTitleAndDescription(title, description)) {

                Job job = new Job();
                job.setTitle(title);
                job.setDescription(description);
                job.setSource(source);

                jobRepo.save(job);
            }
        }

        System.out.println("Jobs fetched from API");
    }
}