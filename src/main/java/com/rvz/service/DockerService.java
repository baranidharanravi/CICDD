package com.rvz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.model.Compliance;
import com.rvz.repo.DockerRepo;


@Service
public class DockerService {

	
	@Autowired
	private DockerRepo dockerRepo;
	
	public List<Compliance> getCompliances() {
		// TODO Auto-generated method stub
		return dockerRepo.findAll() ;
	}

	public String registerCompliances(Compliance compliance) {
		// TODO Auto-generated method stub
		Compliance saved= dockerRepo.save(compliance);
		if(saved!=null)
		{
			return "Saved";
		}
		else
		{
			return "Not Saved";
		}
		}
	}

	

