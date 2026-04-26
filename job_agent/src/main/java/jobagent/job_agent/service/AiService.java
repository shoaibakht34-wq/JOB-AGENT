package jobagent.job_agent.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class AiService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String askLLM(String prompt) {

        String url = "http://localhost:11434/api/generate";

        Map<String, Object> request = new HashMap<>();
        request.put("model", "llama3:8b");
        request.put("prompt", prompt);
        request.put("stream", false);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, entity, Map.class);

        return response.getBody().get("response").toString();
    }

    public String generateCoverLetter(String resume, String job) {
        String prompt = "Write a professional cover letter.\nResume:\n"
                + resume + "\nJob:\n" + job;
        return askLLM(prompt);
    }

    public String analyzeSkillGap(String resume, String job) {
        String prompt = "Find missing skills.\nResume:\n"
                + resume + "\nJob:\n" + job;
        return askLLM(prompt);
    }
}