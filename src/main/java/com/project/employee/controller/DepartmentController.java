package com.project.employee.controller;

import java.util.List;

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

import com.project.employee.model.DepartmentRequest;
import com.project.employee.model.DepartmentResponse;
import com.project.employee.service.DepartmentService;

@RestController
@RequestMapping(path = "/department")
public class DepartmentController {

	private DepartmentService departmentService;

	public DepartmentController(DepartmentService departmentService) {
		super();
		this.departmentService = departmentService;
	}

	@GetMapping(value = "/getAllDepartments")
	public ResponseEntity<List<DepartmentResponse>> getAllDepartments() {
		List<DepartmentResponse> response = departmentService.getAllDepartments();
		return ResponseEntity.ok(response);
	}

	@GetMapping(path = "/getDepartmentByName")
	public ResponseEntity<DepartmentResponse> getDepartmentByName(
			@RequestParam(required = false) String departmentName) {
		DepartmentResponse response = departmentService.getDepartmentByName(departmentName);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/searchDepartments")
	public ResponseEntity<List<DepartmentResponse>> searchDepartments(@RequestParam(required = false) String keyword) {
		List<DepartmentResponse> response = departmentService.searchDepartments(keyword);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/getDepartmentsByPage")
	public ResponseEntity<Page<DepartmentResponse>> getDepartmentsByPage(@RequestParam(required = false) Integer page,
			@RequestParam(required = false) Integer size) {
		Page<DepartmentResponse> response = departmentService.getDepartmentsByPage(page,size);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/createDepartment")
	public ResponseEntity<DepartmentResponse> createDepartment(@RequestBody DepartmentRequest request) {
		DepartmentResponse response = departmentService.createDepartment(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@PatchMapping(value = "/updateDepartment/{departmentId}")
	public ResponseEntity<Void> updateDepartment(@RequestBody DepartmentRequest request,
			@PathVariable Long departmentId) {
		departmentService.updateDepartment(request, departmentId);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping(value = "/deleteDepartment")
	public ResponseEntity<Void> deleteDepartment(@RequestParam Long departmentId) {
		departmentService.deleteDepartment(departmentId);
		return new ResponseEntity<>(HttpStatus.OK);
	}

}
