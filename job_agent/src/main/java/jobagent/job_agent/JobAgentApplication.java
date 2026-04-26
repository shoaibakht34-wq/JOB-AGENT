package jobagent.job_agent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@EnableScheduling
@SpringBootApplication
public class JobAgentApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobAgentApplication.class, args);
	}

}
