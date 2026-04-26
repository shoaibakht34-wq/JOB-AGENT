package jobagent.job_agent.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jobagent.job_agent.entity.Job;
import jobagent.job_agent.entity.Match;
import jobagent.job_agent.repository.JobRepository;
import jobagent.job_agent.repository.MatchRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final MatchRepository matchRepo;
    private final JobRepository jobRepo;

    @GetMapping("/{userId}")
    public List<Map<String, Object>> getDashboard(@PathVariable Long userId) {

        List<Match> matches = matchRepo.findByUserId(userId);

        List<Map<String, Object>> response = new ArrayList<>();

        for (Match m : matches) {

            Job job = jobRepo.findById(m.getJobId()).orElse(null);

            Map<String, Object> data = new HashMap<>();
            data.put("jobTitle", job.getTitle());
            data.put("description", job.getDescription());
            data.put("score", m.getScore());
            data.put("status", m.getStatus());
            data.put("coverLetter", m.getCoverLetter());
            data.put("skillGap", m.getSkillGap());

            response.add(data);
        }

        return response;
    }
}
