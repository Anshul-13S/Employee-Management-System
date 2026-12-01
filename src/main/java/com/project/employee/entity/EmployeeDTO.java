package com.project.employee.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.project.employee.model.EmployeeStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name="Employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "employee_code", nullable = false, unique = true, length = 20)
    private String employeeCode;

    @Column(name = "employee_name", nullable = false, length = 120)
    private String employeeName;

    @Column(name = "employee_email", nullable = false, unique = true, length = 150)
    private String employeeEmail;

    @Column(name = "employee_phone_number", length = 20)
    private String employeePhoneNumber;

    @Column(name = "employee_designation", nullable = false, length = 100)
    private String employeeDesignation;

    @Column(name = "employee_salary", nullable = false, precision = 12, scale = 2)
    private BigDecimal employeeSalary;

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_status", nullable = false, length = 20)
    private EmployeeStatus employeeStatus = EmployeeStatus.ACTIVE;

    @Column(name = "employee_joining_date", nullable = false)
    private LocalDate employeeJoiningDate;

    @Column(name = "employee_exit_date")
    private LocalDate employeeExitDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private DepartmentDTO department;

    @CreationTimestamp
    @Column(name = "employee_created_at", nullable = false, updatable = false)
    private LocalDateTime employeeCreatedAt;

    @UpdateTimestamp
    @Column(name = "employee_updated_at", nullable = false)
    private LocalDateTime employeeUpdatedAt;
    
}
