package jobagent.job_agent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jobagent.job_agent.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
