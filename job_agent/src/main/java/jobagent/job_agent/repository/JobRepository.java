package jobagent.job_agent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jobagent.job_agent.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

    // ✅ Duplicate prevention
    boolean existsByTitleAndDescription(String title, String description);

    // ✅ Used by MatchingService to fetch only useful jobs
    @Query("""
        SELECT j FROM Job j
        WHERE j.description IS NOT NULL
        AND LENGTH(j.description) > 50
        ORDER BY j.id DESC
    """)
    List<Job> findAllValidJobs();
} 