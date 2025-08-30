package com.example.mongodb.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mongodb.model.Employee;
import com.example.mongodb.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	@Autowired 
	EmployeeService employeeService;
	
	@PostMapping("/create")
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
		Employee newEmployee = employeeService.createEmployee(employee);
		return new ResponseEntity<>(newEmployee,HttpStatus.CREATED);
	}
	@GetMapping("/all")
	public List<Employee> getAllEmployees() {
		List<Employee> employeeList = new ArrayList<>();
		try {
			employeeList = employeeService.findAllEmployees();
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return employeeList;
	}
	@GetMapping("/id/{id}")
	public Employee getEmployeeById(@PathVariable("id") String id) {
		Employee employeeList = new Employee();
		
		try {
			employeeList = employeeService.getEmployeeById(id);
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return employeeList;
	}
	@PutMapping("/update")
	public Employee updateEmployee(@RequestBody Employee employee) {
		
		try {
			employeeService.updateEmployee(employee);
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return employee;
	}
	@DeleteMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable("id") String id) {
		try {
			employeeService.deleteEmployee(id);
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return "Employee with ID:"+id+"is deleted.";
	}
}
