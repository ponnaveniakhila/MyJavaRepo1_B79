package com.vcube.empportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.empportal.model.Employee;
import com.vcube.empportal.repo.EmployeeRepo;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepo employeeRepo;

	// Get all employees
	public List<Employee> getAllEmployeeDetails() {
		return employeeRepo.findAll(); // it return list of employee

	}

	// Get one employee
	public Employee getEmployee(Integer eid) {
		return employeeRepo.findById(eid).orElseThrow();

	}

	// add more than one employee
	public List<Employee> addEmployees(List<Employee> emps) {
		return employeeRepo.saveAll(emps);
	}

	// add one employyee
	public Employee addEmployee(Employee emp) {
		return employeeRepo.save(emp);

	}

	// detele employee
	public String deleteemp(Integer eid) {
		employeeRepo.deleteById(eid);
		return "employee deleted" + eid;
	}

//updateing employee
	public Employee updateEmpoyee(Employee emp, Integer eid) {
		Employee empDb = getEmployee(eid);
		empDb.setAge(emp.getAge());
		empDb.setCity(emp.getCity());
		empDb.setEname(emp.getEname());
		empDb.setSalary(emp.getSalary());
		empDb.setState(emp.getState());
		return employeeRepo.save(empDb);

	}
}
