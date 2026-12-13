package com.key_stone.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.key_stone.Entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long>{
	
	Optional<Customer>findByUserEmail(String userEmail);
	boolean existsByUserEmail(String userEmail);
	Optional<Customer>findByPhone(String Phone);
	boolean existsByPhone(String phone);
	

}
