package com.vending.repository;

import com.vending.entity.PersonMtr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonMtrRepository extends JpaRepository<PersonMtr, Integer> {
}
