package com.project.employee.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmployeeRequest {

	private String employeeCode;
	private String employeeName;
	private String employeeEmailId;
	private String employeePhoneNumber;
	private String employeeDesignation;
	private BigDecimal employeeSalary;
	@ToString.Exclude
	private LocalDate employeeExitDate;
	private String employeeDepartment;
}
