package com.project.employee.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.project.employee.model.DepartmentRequest;
import com.project.employee.model.DepartmentResponse;

public interface DepartmentService {

	DepartmentResponse createDepartment(DepartmentRequest request);

	List<DepartmentResponse> getAllDepartments();

	void updateDepartment(DepartmentRequest request, Long departmentId);

	void deleteDepartment(Long departmentId);

	DepartmentResponse getDepartmentByName(String departmentName);
	
	List<DepartmentResponse> searchDepartments(String keyword);

	Page<DepartmentResponse> getDepartmentsByPage(Integer page, Integer size);

}
