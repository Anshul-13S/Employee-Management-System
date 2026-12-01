package com.project.employee.util;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.project.employee.entity.EmployeeDTO;
import com.project.employee.exception.EmployeeException;
import com.project.employee.model.EmployeeRequest;
import com.project.employee.model.ErrorStatus;
import com.project.employee.repository.DepartmentRepository;
import com.project.employee.repository.EmployeeRepository;

@Component
public class EmployeeValidator {

	private EmployeeRepository employeeRepository;

	private DepartmentRepository departmentRepository;

	public EmployeeValidator(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
		this.employeeRepository = employeeRepository;
		this.departmentRepository = departmentRepository;
	}

	public void validateCreateEmployeeRequest(EmployeeRequest employeeRequest) {

		validateCommonFields(employeeRequest);

		if (employeeRepository.findByEmployeeCode(employeeRequest.getEmployeeCode()) != null) {
			throw new EmployeeException(ErrorStatus.EMPLOYEECODENOTUNIQUE.getValue(),
					ErrorStatus.EMPLOYEECODENOTUNIQUE.getReason(), ErrorStatus.EMPLOYEECODENOTUNIQUE.getDescription(),
					HttpStatus.CONFLICT.value());
		}

		if (employeeRepository.findByEmployeeEmail(employeeRequest.getEmployeeEmailId()) != null) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEEMAILIDEXISTS.getValue(),
					ErrorStatus.EMPLOYEEEMAILIDEXISTS.getReason(), ErrorStatus.EMPLOYEEEMAILIDEXISTS.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}

	}

	public void validateUpdateEmployeeRequest(EmployeeRequest employeeRequest,Long employeeId) {

		validateCommonFields(employeeRequest);
		
		EmployeeDTO existingEmployee = employeeRepository.findByEmployeeCode(employeeRequest.getEmployeeCode());
		
//		boolean check = existingEmployee!=null;
//		System.out.println("Check "+check);
//		
		
//		boolean check2= existingEmployee.getEmployeeId().equals(employeeId);
//		System.out.println("Check2 "+check2);
		
		if(existingEmployee!=null && !existingEmployee.getEmployeeId().equals(employeeId))
		{
			throw new EmployeeException(ErrorStatus.EMPLOYEECODENOTUNIQUE.getValue(),
					ErrorStatus.EMPLOYEECODENOTUNIQUE.getReason(), ErrorStatus.EMPLOYEECODENOTUNIQUE.getDescription(),
					HttpStatus.CONFLICT.value());
		}
		
		EmployeeDTO existingEmail = employeeRepository.findByEmployeeEmail(employeeRequest.getEmployeeEmailId());
		
		if(existingEmail!=null && !existingEmail.getEmployeeId().equals(employeeId))
		{
			throw new EmployeeException(ErrorStatus.EMPLOYEEEMAILIDEXISTS.getValue(),
					ErrorStatus.EMPLOYEEEMAILIDEXISTS.getReason(), ErrorStatus.EMPLOYEEEMAILIDEXISTS.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}

	}

	public void validateCommonFields(EmployeeRequest employeeRequest) {
		if (nullObjectCheck(employeeRequest) || checkStringEmptyCheck(employeeRequest.toString())) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEREQUESTVALIDATIONERROR.getValue(),
					ErrorStatus.EMPLOYEEREQUESTVALIDATIONERROR.getReason(),
					ErrorStatus.EMPLOYEEREQUESTVALIDATIONERROR.getDescription(), HttpStatus.NOT_FOUND.value());
		}
		if (nullObjectCheck(employeeRequest.getEmployeeCode())
				|| checkStringEmptyCheck(employeeRequest.getEmployeeCode())) {
			throw new EmployeeException(ErrorStatus.EMPLOYEECODEISNULL.getValue(),
					ErrorStatus.EMPLOYEECODEISNULL.getReason(), ErrorStatus.EMPLOYEECODEISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
		if (nullObjectCheck(employeeRequest.getEmployeeName())
				|| checkStringEmptyCheck(employeeRequest.getEmployeeName())) {
			throw new EmployeeException(ErrorStatus.EMPLOYEENAMEISNULL.getValue(),
					ErrorStatus.EMPLOYEENAMEISNULL.getReason(), ErrorStatus.EMPLOYEENAMEISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
		if (nullObjectCheck(employeeRequest.getEmployeeEmailId())
				|| checkStringEmptyCheck(employeeRequest.getEmployeeEmailId())) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEEMAILIDISNULL.getValue(),
					ErrorStatus.EMPLOYEEEMAILIDISNULL.getReason(), ErrorStatus.EMPLOYEEEMAILIDISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
		if (!employeeRequest.getEmployeeEmailId().contains("@")) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEEMAILIDISINVALID.getValue(),
					ErrorStatus.EMPLOYEEEMAILIDISINVALID.getReason(),
					ErrorStatus.EMPLOYEEEMAILIDISINVALID.getDescription(), HttpStatus.NOT_FOUND.value());
		}

		if (employeeRequest.getEmployeePhoneNumber().length() > 10) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEPHONENOISINVALID.getValue(),
					ErrorStatus.EMPLOYEEPHONENOISINVALID.getReason(),
					ErrorStatus.EMPLOYEEPHONENOISINVALID.getDescription(), HttpStatus.NOT_FOUND.value());
		}
		if (nullObjectCheck(employeeRequest.getEmployeeDesignation())
				|| checkStringEmptyCheck(employeeRequest.getEmployeeDesignation())) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEDESIGNATIONISNULL.getValue(),
					ErrorStatus.EMPLOYEEDESIGNATIONISNULL.getReason(),
					ErrorStatus.EMPLOYEEDESIGNATIONISNULL.getDescription(), HttpStatus.NOT_FOUND.value());
		}
		if (nullObjectCheck(employeeRequest.getEmployeeSalary()) || employeeRequest.getEmployeeSalary() == null) {
			throw new EmployeeException(ErrorStatus.EMPLOYEESALARYISNULL.getValue(),
					ErrorStatus.EMPLOYEESALARYISNULL.getReason(), ErrorStatus.EMPLOYEESALARYISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
		if (nullObjectCheck(employeeRequest.getEmployeeDepartment())
				|| checkStringEmptyCheck(employeeRequest.getEmployeeDepartment())) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEDEPARTMENTISNULL.getValue(),
					ErrorStatus.EMPLOYEEDEPARTMENTISNULL.getReason(),
					ErrorStatus.EMPLOYEEDEPARTMENTISNULL.getDescription(), HttpStatus.NOT_FOUND.value());
		}
	}

	public boolean nullObjectCheck(Object value) {
		return (value == null);
	}

	public boolean checkStringEmptyCheck(String value) {
		return (value == null || value.isEmpty() || value.isBlank());
	}
}
