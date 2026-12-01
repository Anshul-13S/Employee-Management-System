package com.project.employee.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DepartmentRequest {

	private String departmentCode;
	private String departmentName;
	private BigDecimal departmentMinSalary;
	private BigDecimal departmentMaxSalary;
}
