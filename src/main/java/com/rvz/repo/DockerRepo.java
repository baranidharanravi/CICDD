package com.rvz.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rvz.model.Compliance;

@Repository
public interface DockerRepo extends JpaRepository<Compliance, Integer> {

}
