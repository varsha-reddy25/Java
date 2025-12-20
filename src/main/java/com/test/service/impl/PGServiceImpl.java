package com.test.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.Owner;
import com.test.model.PGPlace;
import com.test.repository.PGPlaceRepository;
import com.test.service.PGService;

@Service
public class PGServiceImpl implements PGService {

	@Autowired
	private PGPlaceRepository repo;
	
	@Override
	public List<PGPlace> getPGByCity(Long cityId) {
		
		return repo.findByCityCityIdAndAvailability(cityId, "AVAILABLE");
	}

	@Override
	public List<PGPlace> getPGByLocality(String locality) {
		
		return repo.findByLocalityLocalityNameAndAvailability(locality, "AVAILABLE");
	}

	@Override
	public PGPlace getPGDetails(Long id) {
		PGPlace place =repo.findById(id)
				.orElseThrow(()->new RuntimeException("Invalid Pg Id"));
		place.setVisitorCount(place.getVisitorCount()+1);
		return repo.save(place);
	}

	@Override
	public Owner getOwnerDetails(Long pgId) {
		PGPlace place =repo.findById(pgId)
				.orElseThrow(()->new RuntimeException("Invalid Pg Id"));
		if(!place.getAvailability().equals("AVAILABE")) {
			return null;
		}
		return place.getOwner();
	}

}
