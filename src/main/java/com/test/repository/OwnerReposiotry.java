package com.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.test.model.Owner;

@Repository
public interface OwnerReposiotry extends JpaRepository<Owner, Long>{

}
