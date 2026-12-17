package com.project.employee.util;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.project.employee.entity.DepartmentDTO;
import com.project.employee.exception.DepartmentException;
import com.project.employee.model.DepartmentRequest;
import com.project.employee.model.ErrorStatus;
import com.project.employee.repository.DepartmentRepository;

@Component
public class DepartmentValidator {

	private DepartmentRepository departmentRepository;

	public DepartmentValidator(DepartmentRepository departmentRepository) {
		super();
		this.departmentRepository = departmentRepository;
	}

	public void validateCreateDepartmentRequest(DepartmentRequest request) {

		validateCommonFields(request);

		if (departmentRepository.findByDepartmentCode(request.getDepartmentCode()) != null) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTCODENOTUNIQUE.getValue(),
					ErrorStatus.DEPARTMENTCODENOTUNIQUE.getReason(),
					ErrorStatus.DEPARTMENTCODENOTUNIQUE.getDescription(), HttpStatus.NOT_FOUND.value());
		}

		if (departmentRepository.findByDepartmentName(request.getDepartmentName()) != null) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTNAMENOTUNIQUE.getValue(),
					ErrorStatus.DEPARTMENTNAMENOTUNIQUE.getReason(),
					ErrorStatus.DEPARTMENTNAMENOTUNIQUE.getDescription(), HttpStatus.NOT_FOUND.value());
		}
	}

	public void validateUpdateDepartmentRequest(DepartmentRequest request,Long departmentId) {

		validateCommonFields(request);
		
		DepartmentDTO existingDepartment = departmentRepository.findByDepartmentCode(request.getDepartmentCode());
		
		if(existingDepartment!=null && !existingDepartment.getDepartmentId().equals(departmentId))
		{
			throw new DepartmentException(ErrorStatus.DEPARTMENTCODENOTUNIQUE.getValue(),
					ErrorStatus.DEPARTMENTCODENOTUNIQUE.getReason(),
					ErrorStatus.DEPARTMENTCODENOTUNIQUE.getDescription(), HttpStatus.NOT_FOUND.value());
		}

        DepartmentDTO existingDepartmentName = departmentRepository.findByDepartmentName(request.getDepartmentName());

		if (existingDepartmentName!=null && !existingDepartmentName.getDepartmentId().equals(departmentId)) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTNAMENOTUNIQUE.getValue(),
					ErrorStatus.DEPARTMENTNAMENOTUNIQUE.getReason(),
					ErrorStatus.DEPARTMENTNAMENOTUNIQUE.getDescription(), HttpStatus.NOT_FOUND.value());
		}
	}

	public void validateCommonFields(DepartmentRequest request) {
		if (nullObjectCheck(request) || checkStringEmptyCheck(request.toString())) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTREQUESTVALIDATIONERROR.getValue(),
					ErrorStatus.DEPARTMENTREQUESTVALIDATIONERROR.getReason(),
					ErrorStatus.DEPARTMENTREQUESTVALIDATIONERROR.getDescription(), HttpStatus.NOT_FOUND.value());
		}

		if (nullObjectCheck(request.getDepartmentCode()) || checkStringEmptyCheck(request.getDepartmentCode())) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTCODEISNULL.getValue(),
					ErrorStatus.DEPARTMENTCODEISNULL.getReason(), ErrorStatus.DEPARTMENTCODEISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}

		if (nullObjectCheck(request.getDepartmentName()) || checkStringEmptyCheck(request.getDepartmentName())) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTNAMEISNULL.getValue(),
					ErrorStatus.DEPARTMENTNAMEISNULL.getReason(), ErrorStatus.DEPARTMENTNAMEISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
		if (nullObjectCheck(request.getDepartmentMinSalary()) || request.getDepartmentMinSalary() == null) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTMINSALARYISNULL.getValue(),
					ErrorStatus.DEPARTMENTMINSALARYISNULL.getReason(),
					ErrorStatus.DEPARTMENTMINSALARYISNULL.getDescription(), HttpStatus.NOT_FOUND.value());
		}

		if (nullObjectCheck(request.getDepartmentMaxSalary()) || request.getDepartmentMaxSalary() == null) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTMAXSALARYISNULL.getValue(),
					ErrorStatus.DEPARTMENTMAXSALARYISNULL.getReason(),
					ErrorStatus.DEPARTMENTMAXSALARYISNULL.getDescription(), HttpStatus.NOT_FOUND.value());
		}
	}

	public boolean nullObjectCheck(Object value) {
		return (value == null);
	}

	public boolean checkStringEmptyCheck(String value) {
		return (value == null || value.isEmpty() || value.isBlank());
	}
}
