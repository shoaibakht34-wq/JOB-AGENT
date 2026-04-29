package jobagent.job_agent.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
    name = "matches",
    uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "jobId"})
)
@Data
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long jobId;
    private int score;

    @Column(columnDefinition = "TEXT")
    private String coverLetter;

    @Column(columnDefinition = "TEXT")
    private String skillGap;

    private String status = "PENDING";
    private String reason;
    private String missingSkills;
    private Boolean shouldApply;
}