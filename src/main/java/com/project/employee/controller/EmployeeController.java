package com.project.employee.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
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
	
	private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

	private EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}

	@GetMapping(path="/getAllEmployees")
	public ResponseEntity<List<EmployeeResponse>> getAllEmployees()
	{
		log.info("Inside getAllEmployees API ");
		List<EmployeeResponse> employeeResponse = employeeService.getAllEmployees();
		return ResponseEntity.ok(employeeResponse);	
	}
	
	@GetMapping("/getEmployeeById")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@RequestParam(required = false) Long employeeId)
	{
		log.info("Inside getEmployeeById API ");
		EmployeeResponse response = employeeService.getEmployeeById(employeeId);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/searchEmployees")
	public ResponseEntity<List<EmployeeResponse>> searchEmployees(@RequestParam(required=false) String keyword)
	{
		List<EmployeeResponse> response = employeeService.searchEmployees(keyword);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/getEmployeesPage")
	public ResponseEntity<Page<EmployeeResponse>> getEmployeesPage(@RequestParam(required=false)Integer page,@RequestParam(required=false)Integer size)
	{
		log.info("Inside getEmployeesPage API ");
		log.info("Employee Pagination API processing started ");
		log.info("Employee Pagination API execution started ");
		log.info("Employee Pagination Request Started ");
		Page<EmployeeResponse> response = employeeService.getEmployeesByPage(page,size);
		
		return ResponseEntity.ok(response);
	}
	
	@PostMapping(path="/createEmployee")
	public ResponseEntity<EmployeeResponse> createEmployee(@RequestBody EmployeeRequest employeeRequest)
	{
		log.info("Inside createEmployee API ");
		log.info("Employee Create API processing started ");
		EmployeeResponse employeeResponse = employeeService.createEmployee(employeeRequest);
		
		return new ResponseEntity<>(employeeResponse,HttpStatus.CREATED);
	}
	
	@PatchMapping(path="/updateEmployee/{employeeId}")
	public ResponseEntity<Void> updateEmployee(@RequestBody EmployeeRequest employeeRequest, @PathVariable Long employeeId)
	{
		log.info("Inside updateEmployee API ");
		employeeService.updateEmployee(employeeRequest,employeeId);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@DeleteMapping(path="/deleteEmployee")
	public ResponseEntity<Void> deleteEmployee(@RequestParam Long employeeId)
	{
		log.info("Inside deleteEmployee API ");
		employeeService.deleteEmployee(employeeId);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
}
