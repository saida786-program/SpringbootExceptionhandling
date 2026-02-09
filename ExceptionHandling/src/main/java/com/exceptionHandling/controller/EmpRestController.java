package com.exceptionHandling.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.exceptionHandling.customexception.EmpNotFoundException;
import com.exceptionHandling.entity.Emp;
import com.exceptionHandling.service.EmpService;

@RestController
public class EmpRestController {
	
//we are using tradional way is try and catch then i have 100 endpoints then 100 times i want to writeen
//then it is duplicate code and any changes required then i need to change all endpoints.
	

//To Oberride that problem we go for exception handler then only one controller it will work
//then i have 100 endpoints then 100 exception handller methods we need to write againe duplicate or repeted code.
	
//To overcome that problems we @restcontolleradvice it is handle the exception globally for all controllers
//annonated with @RestController.
	
	private EmpService empService;

	public EmpRestController(EmpService empService) {
		super();
		this.empService = empService;
	}
	
	@PostMapping("/save")
	public ResponseEntity<String> save(@RequestBody Emp emp){
		
		String save = empService.save(emp);
		
		return new ResponseEntity<String>(save,HttpStatus.CREATED);
	}
	
	@GetMapping("/emp/{id}")
	public ResponseEntity<?> getId(@PathVariable Integer id){
		
//		try {
			Emp e=empService.get(id).orElseThrow(()->new EmpNotFoundException(" Emp not found with Id :"+id));
			
			return new ResponseEntity<Emp>(e,HttpStatus.NOT_FOUND);
			
//			}catch (EmpNotFoundException e) {
//				
//				ErrorMessage em=new ErrorMessage(LocalDate.now(), e.getMessage(), " Emp not found with Id :");
//				
//				return new ResponseEntity<ErrorMessage>(em,HttpStatus.NOT_FOUND);
//			}
	
	}
	
	@GetMapping("/emp/name/{name}")
	public ResponseEntity<?> name(@PathVariable String name){
		
			Emp e=empService.name(name).orElseThrow(()->new EmpNotFoundException(" Emp not found with Id :"+name));
			
			return new ResponseEntity<Emp>(e,HttpStatus.NOT_FOUND);
	
	}
	
	//repeted config
//	@ExceptionHandler
//	public ResponseEntity<?> exceptionDemo(EmpNotFoundException e){
//		
//		ErrorMessage em=new ErrorMessage(LocalDate.now(), e.getMessage(), " Emp not found with Id :");
//		
//		return new ResponseEntity<ErrorMessage>(em,HttpStatus.NOT_FOUND);
//	}
	
	

}
