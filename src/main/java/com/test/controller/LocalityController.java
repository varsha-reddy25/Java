package com.test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.model.Locality;
import com.test.repository.LocalityRepository;

@RestController
@RequestMapping("/locality")
public class LocalityController {

	@Autowired
	private LocalityRepository repo;
	
	@PostMapping("/add")
	public Locality addLocality(@RequestBody Locality locality) {
		Locality saved =repo.save(locality);
		return repo.findById(saved.getLocalityId()).orElse(saved);
	}
}
