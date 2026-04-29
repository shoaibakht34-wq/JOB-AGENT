package jobagent.job_agent.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardResponsee {

    private Long matchId;
    private String jobTitle;
    private String description;
    private int score;
    private String status;
    private String coverLetter;
    private String skillGap;
    private String jobUrl;
}