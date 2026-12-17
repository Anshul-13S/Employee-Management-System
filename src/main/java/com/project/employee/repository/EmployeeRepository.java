package com.project.employee.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.employee.entity.EmployeeDTO;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeDTO, Long> {

	public EmployeeDTO findByEmployeeCode(String employeeCode);

	public EmployeeDTO findByEmployeeEmail(String employeeEmailId);

	public List<EmployeeDTO> findByEmployeeCodeContainingIgnoreCaseOrEmployeeDesignationContainingIgnoreCase(
			String employeeCode, String employeeDesignation);
	
	public Page<EmployeeDTO> findAll(Pageable pageable);
}
