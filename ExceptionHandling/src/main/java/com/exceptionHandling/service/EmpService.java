package com.exceptionHandling.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.exceptionHandling.entity.Emp;
import com.exceptionHandling.repo.EmpRepo;

@Service
public class EmpService {
	
	Logger l=LoggerFactory.getLogger(EmpService.class);
	
	private EmpRepo empRepo;

	public EmpService(EmpRepo empRepo) {
		super();
		this.empRepo = empRepo;
	}
	
	
	public String save(@RequestBody Emp emp){
		
		Emp save = empRepo.save(emp);
		
		return "Succesfully Register :"+save.getId();
		
	}
	
	public Optional<Emp> get(Integer id) {
		
		Optional<Emp> byId = empRepo.findById(id);
		
		return byId;
	}
	
	public Optional<Emp> name(String name){
		
		return empRepo.findByName(name);
	}
	
	

}
