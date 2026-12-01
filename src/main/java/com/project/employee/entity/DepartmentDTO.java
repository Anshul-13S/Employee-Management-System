package com.project.employee.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="Department")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DepartmentDTO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "department_code", nullable = false, unique = true, length = 20)
    private String departmentCode;

    @Column(name = "department_name", nullable = false, unique = true, length = 100)
    private String departmentName;

    @Column(name = "department_min_salary", nullable = false, precision = 12, scale = 2)
    private BigDecimal departmentMinSalary;

    @Column(name = "department_max_salary", nullable = false, precision = 12, scale = 2)
    private BigDecimal departmentMaxSalary;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
    private List<EmployeeDTO> employees = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "department_created_at", nullable = false, updatable = false)
    private LocalDateTime departmentCreatedAt;

    @UpdateTimestamp
    @Column(name = "department_updated_at", nullable = false)
    private LocalDateTime departmentUpdatedAt;
    
}
