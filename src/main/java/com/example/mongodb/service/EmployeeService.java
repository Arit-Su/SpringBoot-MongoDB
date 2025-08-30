package com.example.mongodb.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.aggregation.StringOperators.Split;
import org.springframework.stereotype.Service;

import com.example.mongodb.model.Employee;
import com.example.mongodb.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository employeeRepository;
	//create
	public Employee createEmployee(Employee employee) {
		try {
			employee.setId(UUID.randomUUID().toString().split("-")[0]);
			employeeRepository.save(employee);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employee;
	}
	//read
	public List<Employee> findAllEmployees(){
		return employeeRepository.findAll();
	}
	//read
	public Employee getEmployeeById(String id) {
	return employeeRepository.findById(id).get();	
	}
	//update
	public Employee updateEmployee(Employee employee) {
		Employee specificEmployee = employeeRepository.findById(employee.getId()).get();
		try {
			specificEmployee.setFirstName(employee.getFirstName());
			specificEmployee.setLastName(employee.getLastName());
			specificEmployee.setDepartment(employee.getDepartment());
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return employeeRepository.save(specificEmployee);
	}
	//delete
	public String deleteEmployee(String id) {
		try {
			employeeRepository.deleteById(id);
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return "Employee with ID:" + id + "is deleted";
	}
}
