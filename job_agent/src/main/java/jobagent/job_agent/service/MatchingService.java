package jobagent.job_agent.service;

import java.util.*;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import jobagent.job_agent.entity.Job;
import jobagent.job_agent.entity.Match;
import jobagent.job_agent.entity.User;
import jobagent.job_agent.repository.JobRepository;
import jobagent.job_agent.repository.MatchRepository;
import jobagent.job_agent.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MatchingService {

    private final UserRepository userRepo;
    private final JobRepository jobRepo;
    private final MatchRepository matchRepo;
    private final RedisTemplate<String, Object> redisTemplate;
    private final AiService aiService;

    public void matchJobs() {

        List<User> users = userRepo.findAll();
        List<Job> jobs = jobRepo.findAll().stream().limit(2).toList(); // limit for performance

        Set<String> existingMatches = new HashSet<>();

        matchRepo.findAll().forEach(m ->
            existingMatches.add(m.getUserId() + "-" + m.getJobId())
        );

        for (User user : users) {
            for (Job job : jobs) {

                int score = calculateScore(user, job);

                System.out.println(
                    "Score: " + score +
                    " | User: " + user.getResumeText() +
                    " | Job: " + job.getDescription()
                );

                String key = user.getId() + "-" + job.getId();

                if (score > 50 && !existingMatches.contains(key)) {

                    Match match = new Match();
                    match.setUserId(user.getId());
                    match.setJobId(job.getId());
                    match.setScore(score);
                    match.setStatus("PENDING");

                    matchRepo.save(match);
                    existingMatches.add(key);

                    
                    aiService.generateAndSaveAI(
                        match.getId(),
                        user.getResumeText(),
                        job.getDescription()
                    );

                    System.out.println(" Match saved (AI pending): User " 
                        + user.getId() + " Job " + job.getId());
                }
            }
        }
    }

    private Set<String> getUserSkills(User user) {

        try {
            String key = "user_skills:" + user.getId();

            Set<String> skills = (Set<String>) redisTemplate.opsForValue().get(key);

            if (skills == null) {
                skills = new HashSet<>(
                    Arrays.asList(user.getResumeText().toLowerCase().split(" "))
                );
                redisTemplate.opsForValue().set(key, skills);

                System.out.println(" Loaded skills into Redis for user " + user.getId());
            }

            return skills;

        } catch (Exception e) {
            
            System.out.println("Redis failed, using fallback");
            return new HashSet<>(
                Arrays.asList(user.getResumeText().toLowerCase().split(" "))
            );
        }
    }

    private int calculateScore(User user, Job job) {

        Set<String> userSkills = getUserSkills(user);

        Set<String> jobWords = new HashSet<>(
            Arrays.asList(job.getDescription().toLowerCase().split(" "))
        );

        Set<String> common = new HashSet<>(userSkills);
        common.retainAll(jobWords);

        int score = common.size() * 20;

        return Math.min(score, 100);
    }
}