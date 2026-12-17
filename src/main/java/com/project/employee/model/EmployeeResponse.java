package com.project.employee.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
public class EmployeeResponse {
	
	private Long employeeId;
	private String employeeCode;
	private String employeeName;
	private String employeeEmailId;
	private String employeePhoneNumber;
	private String employeeDesignation;
	private BigDecimal employeeSalary;
	private String employeeStatus;
	private LocalDate employeeJoiningDate;
	private LocalDate employeeExitDate;
	private String employeeDepartment;
	private LocalDateTime employeeCreatedAt;
	private LocalDateTime employeeUpdatedAt;
}
