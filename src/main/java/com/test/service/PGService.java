package com.test.service;

import java.util.List;

import com.test.model.Owner;
import com.test.model.PGPlace;

public interface PGService {

	List<PGPlace> getPGByCity(Long cityId);
	List<PGPlace> getPGByLocality(String locality);
	PGPlace getPGDetails(Long id);
	Owner getOwnerDetails(Long pgId);
}
