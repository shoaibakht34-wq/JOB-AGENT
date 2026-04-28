package jobagent.job_agent.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jobagent.job_agent.service.ResumeService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/upload/{userId}")
    public String uploadResume(
            @PathVariable Long userId,
            @RequestParam("file") MultipartFile file
    ) {
        return resumeService.uploadAndParse(userId, file);
    }
}