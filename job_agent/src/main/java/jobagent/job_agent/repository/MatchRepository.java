package jobagent.job_agent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jobagent.job_agent.entity.Match;

public interface MatchRepository extends JpaRepository<Match, Long> {
    List<Match> findByUserId(Long userId);
    boolean existsByUserIdAndJobId(Long userId, Long jobId);
}
