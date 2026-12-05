package com.project.employee.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.employee.model.EmployeeRequest;
import com.project.employee.model.EmployeeResponse;
import com.project.employee.service.EmployeeService;

@RestController
@RequestMapping(value="/employee")
public class EmployeeController {

	private EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}

	@GetMapping(path="/getAllEmployees")
	public ResponseEntity<List<EmployeeResponse>> getAllEmployees()
	{
		List<EmployeeResponse> employeeResponse = employeeService.getAllEmployees();
		return ResponseEntity.ok(employeeResponse);	
	}
	
	@GetMapping("/getEmployeeById")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@RequestParam(required = false) Long employeeId)
	{
		EmployeeResponse response = employeeService.getEmployeeById(employeeId);
		
		return ResponseEntity.ok(response);
	}
	
	@PostMapping(path="/createEmployee")
	public ResponseEntity<EmployeeResponse> createEmployee(@RequestBody EmployeeRequest employeeRequest)
	{
		EmployeeResponse employeeResponse = employeeService.createEmployee(employeeRequest);
		
		return new ResponseEntity<>(employeeResponse,HttpStatus.CREATED);
	}
	
	@PatchMapping(path="/updateEmployee/{employeeId}")
	public ResponseEntity<Void> updateEmployee(@RequestBody EmployeeRequest employeeRequest, @PathVariable Long employeeId)
	{
		employeeService.updateEmployee(employeeRequest,employeeId);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@DeleteMapping(path="/deleteEmployee")
	public ResponseEntity<Void> deleteEmployee(@RequestParam Long employeeId)
	{
		employeeService.deleteEmployee(employeeId);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
}
