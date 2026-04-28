package jobagent.job_agent.service;

import java.io.InputStream;
import java.util.Map;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jobagent.job_agent.entity.User;
import jobagent.job_agent.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final UserRepository userRepo;
    private final AiService aiService;

    public String uploadAndParse(Long userId, MultipartFile file) {

        try {
            // =========================
            // 1. Extract PDF Text
            // =========================
            InputStream input = file.getInputStream();
            PDDocument document = PDDocument.load(input);

            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);

            document.close();

            // 🔥 Clean text (important)
            text = cleanText(text);

            // =========================
            // 2. Save raw resume
            // =========================
            User user = userRepo.findById(userId).orElseThrow();
            user.setResumeText(text);

            // =========================
            // 3. AI Parsing (SAFE)
            // =========================
            try {
                Map<String, Object> parsed = aiService.extractResumeData(text);

                if (parsed != null) {
                    user.setSkills(
                        parsed.getOrDefault("skills", "[]").toString()
                    );

                    user.setRole(
                        parsed.getOrDefault("role", "Unknown").toString()
                    );
                }

            } catch (Exception aiError) {
                System.out.println("⚠ AI parsing failed, using fallback");

                // fallback: basic extraction
                user.setSkills(extractBasicSkills(text));
                user.setRole("Unknown");
            }

            userRepo.save(user);

            return "Resume uploaded & processed successfully ✅";

        } catch (Exception e) {
            throw new RuntimeException("Resume parsing failed: " + e.getMessage());
        }
    }

    // =========================
    // 🔥 Clean messy PDF text
    // =========================
    private String cleanText(String text) {
        return text
                .replaceAll("\\s+", " ")
                .replaceAll("[^\\x00-\\x7F]", "") // remove weird chars
                .trim();
    }

    // =========================
    // 🧠 Fallback skill extraction
    // =========================
    private String extractBasicSkills(String text) {

        String[] commonSkills = {
            "java", "spring", "react", "node", "sql",
            "mongodb", "docker", "aws", "kubernetes"
        };

        String lower = text.toLowerCase();
        StringBuilder skills = new StringBuilder();

        for (String skill : commonSkills) {
            if (lower.contains(skill)) {
                skills.append(skill).append(", ");
            }
        }

        return skills.length() > 0 ? skills.toString() : "Not detected";
    }
}