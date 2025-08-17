package com.demo.bnp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.bnp.entity.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet,Long> {

}
