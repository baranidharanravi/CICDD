package com.rvz.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "com.rvz.repo")
@EntityScan(basePackages = "com.rvz.model")
@SpringBootApplication(scanBasePackages = {"com.rvz"})
public class SampleProjectDockerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SampleProjectDockerApplication.class, args);
	}

}
