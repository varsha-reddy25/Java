package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.model.Owner;
import com.test.model.PGPlace;
import com.test.service.OwnerService;

@RestController
@RequestMapping("/owner/places")
public class OwnerController {

	@Autowired
	private OwnerService service;
	
	@PostMapping("/register")
	public Owner Register(@RequestBody Owner owner) {
		return service.registerOwner(owner);
	}
	@PostMapping("/add")
	public PGPlace add(@RequestBody PGPlace place) {
		return service.addPlace(place);
	}
	
	@GetMapping("onwer/{ownerid}")
	public List<PGPlace> list(@PathVariable Long OwnerId){
		return service.getOwnerPlaces(OwnerId);
	}
	
	@PutMapping("/{id}")
	public PGPlace updateStatus(@PathVariable Long id,@RequestParam String status) {
		return service.changeStatus(id, status);
	}
}
