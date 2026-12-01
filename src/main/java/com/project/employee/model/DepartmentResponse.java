package com.project.employee.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class DepartmentResponse {

	private Long departmentId;
	private String departmentCode;
	private String departmentName;
	private BigDecimal departmentMinSalary;
	private BigDecimal departmentMaxSalary;
	private boolean active;
	private LocalDateTime departmentCreatedAt;
	private LocalDateTime departmentUpdatedAt;
}
