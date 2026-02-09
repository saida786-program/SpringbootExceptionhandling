package com.exceptionHandling.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exceptionHandling.entity.Emp;

public interface EmpRepo extends JpaRepository<Emp, Integer>{
	
	
	public Optional<Emp> findByName(String name);

}
