package com.project.employee.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.project.employee.model.EmployeeRequest;
import com.project.employee.model.EmployeeResponse;

public interface EmployeeService {

	EmployeeResponse createEmployee(EmployeeRequest employeeRequest);
	
	void updateEmployee(EmployeeRequest employeeRequest,Long employeeId);

	List<EmployeeResponse> getAllEmployees();

	void deleteEmployee(Long employeeId);

	EmployeeResponse getEmployeeById(Long employeeId);

	List<EmployeeResponse> searchEmployees(String keyword);

	Page<EmployeeResponse> getEmployeesByPage(Integer page, Integer size);

}
