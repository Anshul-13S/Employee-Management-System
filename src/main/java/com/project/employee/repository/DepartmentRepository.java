package com.project.employee.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.project.employee.entity.DepartmentDTO;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentDTO,Long> {

	public DepartmentDTO findByDepartmentName(String departmentName);
	
	public DepartmentDTO findByDepartmentCode(String departmentCode);
	
	 List<DepartmentDTO> findByDepartmentNameContainingIgnoreCaseOrDepartmentCodeContainingIgnoreCase(
	            String departmentName, String departmentCode);
	 
	 Page<DepartmentDTO> findAll(Pageable pageable);
}
