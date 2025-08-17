package com.demo.bnp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.bnp.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address,Long> {

}
