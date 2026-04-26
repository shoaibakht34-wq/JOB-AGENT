package jobagent.job_agent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jobagent.job_agent.entity.Match;

public interface MatchRepository extends JpaRepository<Match, Long> {
    boolean existsByUserIdAndJobId(Long userId, Long jobId);
}
