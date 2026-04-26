package jobagent.job_agent.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jobagent.job_agent.service.AiService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/cover-letter")
    public String cover(@RequestBody Map<String, String> req) {
        return aiService.generateCoverLetter(req.get("resume"), req.get("job"));
    }

    @PostMapping("/skill-gap")
    public String gap(@RequestBody Map<String, String> req) {
        return aiService.analyzeSkillGap(req.get("resume"), req.get("job"));
    }
}
