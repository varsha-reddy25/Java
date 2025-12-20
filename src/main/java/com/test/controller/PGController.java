package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.model.Owner;
import com.test.model.PGPlace;
import com.test.service.PGService;

@RestController
@RequestMapping("/pg")
public class PGController {

	@Autowired
	private PGService service;
	
	@GetMapping("/{cityid}")
	public List<PGPlace> getByCity(@PathVariable Long cityId){
		return service.getPGByCity(cityId);
	}
	
	@GetMapping("/locality/{name}")
	public List<PGPlace> getByLocality(@PathVariable String name){
		return service.getPGByLocality(name);
	}
	
	@GetMapping("/details/{id}")
	public PGPlace details(@PathVariable Long id) {
		return service.getPGDetails(id);
	}
	
	@GetMapping("/owner/{id}")
	public Owner owner(@PathVariable Long id) {
		return service.getOwnerDetails(id);
	}
}
