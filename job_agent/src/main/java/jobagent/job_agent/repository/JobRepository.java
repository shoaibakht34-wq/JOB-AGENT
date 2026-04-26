package jobagent.job_agent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jobagent.job_agent.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
    boolean existsByTitleAndDescription(String title, String description);
}