package jobagent.job_agent.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jobagent.job_agent.entity.Job;
import jobagent.job_agent.repository.JobRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobRepository jobRepo;

    @PostMapping
    public Job create(@RequestBody Job job) {
        return jobRepo.save(job);
    }

    @GetMapping
    public List<Job> getAll() {
        return jobRepo.findAll();
    }
}
