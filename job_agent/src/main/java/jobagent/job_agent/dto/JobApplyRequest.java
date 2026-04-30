package jobagent.job_agent.dto;

import lombok.Data;

@Data
public class JobApplyRequest {

    // Existing fields (KEEP)
    private Long userId;
    private String jobTitle;
    private String company;
    private String description;

    // NEW fields (ADD for extension + multi-site auto apply)
    private String jobUrl;
    private String platform; // LinkedIn / Indeed / Naukri / Wellfound etc.
    private String location;
    private String recruiterName;

}