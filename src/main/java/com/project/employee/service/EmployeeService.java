package com.project.employee.service;

import java.util.List;

import com.project.employee.model.EmployeeRequest;
import com.project.employee.model.EmployeeResponse;

//Git practice: EmployeeService modification.

public interface EmployeeService {

	EmployeeResponse createEmployee(EmployeeRequest employeeRequest);
	
	void updateEmployee(EmployeeRequest employeeRequest,Long employeeId);

	List<EmployeeResponse> getAllEmployees();

	void deleteEmployee(Long employeeId);

	EmployeeResponse getEmployeeById(Long employeeId);

	List<EmployeeResponse> searchEmployees(String keyword);

}
