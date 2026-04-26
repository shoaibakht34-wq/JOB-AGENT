package jobagent.job_agent.service;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import jobagent.job_agent.entity.Match;
import jobagent.job_agent.repository.MatchRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AiService {

    private final MatchRepository matchRepo;

    private final RestTemplate restTemplate = new RestTemplateBuilder()
            .setConnectTimeout(Duration.ofSeconds(5))
            .setReadTimeout(Duration.ofSeconds(120))
            .build();

    public String askLLM(String prompt) {

        String url = "http://localhost:11434/api/generate";

        Map<String, Object> request = new HashMap<>();
        request.put("model", "phi");
        request.put("prompt", prompt);
        request.put("stream", false);

        try {
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request);

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(url, entity, Map.class);

            return response.getBody().get("response").toString();

        } catch (Exception e) {
            System.out.println(" AI Error: " + e.getMessage());
            return "AI generation failed";
        }
    }

    public String generateCoverLetter(String resume, String job) {
        String prompt = "Write a SHORT professional cover letter (max 120 words).\n\n"
                + "Resume:\n" + resume + "\n\nJob:\n" + job;
        return askLLM(prompt);
    }
    public String analyzeSkillGap(String resume, String job) {
        String prompt = "List missing skills in bullet points.\n\n"
                + "Resume:\n" + resume + "\n\nJob:\n" + job;
        return askLLM(prompt);
    }

    @Async
    public void generateAndSaveAI(Long matchId, String resume, String job) {
         Match match = matchRepo.findById(matchId).orElseThrow();
        try {
            System.out.println(" Generating AI for Match ID: " + match.getId());

            String cover = generateCoverLetter(resume, job);
            String gap = analyzeSkillGap(resume, job);

            match.setCoverLetter(cover);
            match.setSkillGap(gap);

            matchRepo.save(match);
            match.setStatus("DONE");

            System.out.println("AI Generated for Match ID: " + match.getId());

        } catch (Exception e) {
            System.out.println(" Async AI Failed: " + e.getMessage());
        }
    }
    public String generateApplySummary(String resume, String job) {
    String prompt = "Summarize why this candidate is perfect for this job in 3 bullet points.\nResume:\n"
            + resume + "\nJob:\n" + job;

    return askLLM(prompt);
}
}