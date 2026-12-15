package com.vcube.empportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.empportal.model.Employee;
import com.vcube.empportal.repo.EmployeeRepo;
import com.vcube.empportal.service.EmployeeService;

//http://localhost:8080/hello
@RestController
public class HelloController {

	@Autowired
	EmployeeService empservice;

	// http://localhost:8080/getemplist this is end point
	@GetMapping("/getemplist")
	List<Employee> getAllEmployeeDetails() {
		return empservice.getAllEmployeeDetails(); // it return list of employee

	}

	// http://localhost:8080/getemp/1
	@GetMapping("/getemp/{eid}")
	Employee getEmployee(@PathVariable Integer eid) {
		return empservice.getEmployee(eid);

	}

	// http://localhost:8080/addemps
	@PostMapping("/addemps")
	public List<Employee> addEmployees(@RequestBody List<Employee> emps) { // add multiple emps using list
		return empservice.addEmployees(emps);
	}

	// http://localhost:8080/addemp end point
	@PostMapping("/addemp")
	Employee addEmployee(@RequestBody Employee emp) {// // @RequestBody converts incoming JSON into a Java object.
		return empservice.addEmployee(emp);

	}

	// http://localhost:8080/deleteemp/1
	@DeleteMapping("/deleteemp/{eid}")
	String deleteemp(@PathVariable Integer eid) {
		return empservice.deleteemp(eid);

	}

	// http://localhost:8080/updateemp/3
	@PutMapping("/updateemp/{eid}")
	Employee updateEmpoyee(@RequestBody Employee emp, @PathVariable Integer eid) {

		return empservice.updateEmpoyee(emp, eid);

	}

}
