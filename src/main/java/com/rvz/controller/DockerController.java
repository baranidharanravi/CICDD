package com.rvz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.model.Compliance;
import com.rvz.service.DockerService;

@RestController
@RequestMapping("/docker")
@CrossOrigin(origins = "http://localhost:5173")
public class DockerController {
	
	@Autowired
	private DockerService dockerService;
	
	@GetMapping
	public List<Compliance> getCompliances()
	{
		return dockerService.getCompliances();	
	}
	
	@PostMapping
	public String registerCompliances( @RequestBody Compliance compliance)
	{
		return dockerService.registerCompliances(compliance);
	}
	

}
