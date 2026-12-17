package com.project.employee.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.project.employee.entity.DepartmentDTO;
import com.project.employee.entity.EmployeeDTO;
import com.project.employee.exception.EmployeeException;
import com.project.employee.model.EmployeeRequest;
import com.project.employee.model.EmployeeResponse;
import com.project.employee.model.EmployeeStatus;
import com.project.employee.model.ErrorStatus;
import com.project.employee.repository.DepartmentRepository;
import com.project.employee.repository.EmployeeRepository;
import com.project.employee.service.EmployeeService;
import com.project.employee.util.EmployeeValidator;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository employeeRepository;

	private EmployeeValidator employeeValidator;

	private DepartmentRepository departmentRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeValidator employeeValidator,
			DepartmentRepository departmentRepository) {
		this.employeeRepository = employeeRepository;
		this.employeeValidator = employeeValidator;
		this.departmentRepository = departmentRepository;
	}

	@Override
	public List<EmployeeResponse> getAllEmployees() {

		List<EmployeeResponse> employeeResponse = new ArrayList<>();

		List<EmployeeDTO> employeeDTO = employeeRepository.findAll();

		for (EmployeeDTO emp : employeeDTO) {
			EmployeeResponse response = mapToResponse(emp);
			employeeResponse.add(response);
		}
		return employeeResponse;
	}

	@Override
	public EmployeeResponse getEmployeeById(Long employeeId) {

		if (employeeId == null) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEIDISNULL.getValue(),
					ErrorStatus.EMPLOYEEIDISNULL.getReason(), ErrorStatus.EMPLOYEEIDISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}

		EmployeeDTO employeeDTO = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new EmployeeException(ErrorStatus.EMPLOYEEIDDONOTEXIST.getValue(),
						ErrorStatus.EMPLOYEEIDDONOTEXIST.getReason(), ErrorStatus.EMPLOYEEIDDONOTEXIST.getDescription(),
						HttpStatus.NOT_FOUND.value()));

		return mapToResponse(employeeDTO);
	}

	@Override
	public List<EmployeeResponse> searchEmployees(String keyword) {

		if (keyword == null || keyword.isBlank()) {
			throw new EmployeeException(ErrorStatus.EMPLOYEESEARCHKEYISNULL.getValue(),
					ErrorStatus.EMPLOYEESEARCHKEYISNULL.getReason(),
					ErrorStatus.EMPLOYEESEARCHKEYISNULL.getDescription(), HttpStatus.BAD_REQUEST.value());
		}

		if(keyword.length()>100)
		{
			throw new EmployeeException(ErrorStatus.EMPLOYEESEARCHKEYTOOLONG.getValue(),
					ErrorStatus.EMPLOYEESEARCHKEYTOOLONG.getReason(),
					ErrorStatus.EMPLOYEESEARCHKEYTOOLONG.getDescription(), HttpStatus.BAD_REQUEST.value());
		}
		
		List<EmployeeResponse> responseList = new ArrayList<>();

		List<EmployeeDTO> employeeDTOList = employeeRepository
				.findByEmployeeCodeContainingIgnoreCaseOrEmployeeDesignationContainingIgnoreCase(keyword, keyword);
		
		for(EmployeeDTO dto : employeeDTOList)
		{
			EmployeeResponse response = mapToResponse(dto);
			
			responseList.add(response);
		}

		return responseList;
	}
	
	@Override
	public Page<EmployeeResponse> getEmployeesByPage(Integer page, Integer size) {
		
		validatePageAndSize(page,size);
		
		Pageable pageable = PageRequest.of(page, size,Sort.by(Sort.Direction.ASC, "employeeId"));
		
		Page<EmployeeDTO> employeePage = employeeRepository.findAll(pageable);
		
		return employeePage.map(this::mapToResponse);
	}

	@Override
	public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {

		employeeValidator.validateCreateEmployeeRequest(employeeRequest);

		DepartmentDTO departmentDTO = departmentRepository
				.findByDepartmentName(employeeRequest.getEmployeeDepartment());

		if (departmentDTO == null) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEDEPARTMENTISINVALID.getValue(),
					ErrorStatus.EMPLOYEEDEPARTMENTISINVALID.getReason(),
					ErrorStatus.EMPLOYEEDEPARTMENTISINVALID.getDescription(), HttpStatus.NOT_FOUND.value());
		}

		EmployeeDTO employeeDTO = new EmployeeDTO();
		employeeDTO.setEmployeeCode(employeeRequest.getEmployeeCode());
		employeeDTO.setEmployeeName(employeeRequest.getEmployeeName());
		employeeDTO.setEmployeeEmail(employeeRequest.getEmployeeEmailId());
		employeeDTO.setEmployeePhoneNumber(employeeRequest.getEmployeePhoneNumber());
		employeeDTO.setEmployeeDesignation(employeeRequest.getEmployeeDesignation());
		employeeDTO.setEmployeeSalary(employeeRequest.getEmployeeSalary());
		employeeDTO.setEmployeeJoiningDate(LocalDate.now());
		employeeDTO.setDepartment(departmentDTO);
		employeeDTO.setEmployeeCreatedAt(LocalDateTime.now());
		employeeDTO.setEmployeeUpdatedAt(LocalDateTime.now());

		employeeRepository.save(employeeDTO);

		return mapToResponse(employeeDTO);
	}

	@Override
	public void updateEmployee(EmployeeRequest employeeRequest, Long employeeId) {

		checkEmployeeIdAndValidate(employeeId);

		employeeValidator.validateUpdateEmployeeRequest(employeeRequest, employeeId);

		EmployeeDTO employeeDTO = employeeRepository.findById(employeeId).get();

		DepartmentDTO departmentDTO = departmentRepository
				.findByDepartmentName(employeeRequest.getEmployeeDepartment());

		if (departmentDTO == null) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEDEPARTMENTISINVALID.getValue(),
					ErrorStatus.EMPLOYEEDEPARTMENTISINVALID.getReason(),
					ErrorStatus.EMPLOYEEDEPARTMENTISINVALID.getDescription(), HttpStatus.NOT_FOUND.value());
		}
		employeeDTO.setEmployeeId(employeeId);
		employeeDTO.setEmployeeCode(employeeRequest.getEmployeeCode());
		employeeDTO.setEmployeeName(employeeRequest.getEmployeeName());
		employeeDTO.setEmployeeEmail(employeeRequest.getEmployeeEmailId());
		employeeDTO.setEmployeePhoneNumber(employeeRequest.getEmployeePhoneNumber());
		employeeDTO.setEmployeeDesignation(employeeRequest.getEmployeeDesignation());
		employeeDTO.setEmployeeSalary(employeeRequest.getEmployeeSalary());
		if (employeeRequest.getEmployeeExitDate() != null) {
			if (employeeRequest.getEmployeeExitDate().isBefore(employeeDTO.getEmployeeJoiningDate())) {
				throw new EmployeeException(ErrorStatus.EMPLOYEEEXITDATEISINVALID.getValue(),
						ErrorStatus.EMPLOYEEEXITDATEISINVALID.getReason(),
						ErrorStatus.EMPLOYEEEXITDATEISINVALID.getDescription(), HttpStatus.NOT_FOUND.value());
			}
			employeeDTO.setEmployeeStatus(EmployeeStatus.TERMINATED);
			employeeDTO.setEmployeeExitDate(employeeRequest.getEmployeeExitDate());
		}

		employeeDTO.setDepartment(departmentDTO);
		employeeDTO.setEmployeeUpdatedAt(LocalDateTime.now());

		employeeRepository.save(employeeDTO);
	}

	@Override
	public void deleteEmployee(Long employeeId) {

		if (employeeRepository.findById(employeeId).isEmpty()) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEIDDONOTEXIST.getValue(),
					ErrorStatus.EMPLOYEEIDDONOTEXIST.getReason(), ErrorStatus.EMPLOYEEIDDONOTEXIST.getDescription(),
					HttpStatus.NOT_FOUND.value());
		} else {
			employeeRepository.deleteById(employeeId);
		}
	}

	private void checkEmployeeIdAndValidate(Long employeeId) {
		if (employeeId == null) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEIDISNULL.getValue(),
					ErrorStatus.EMPLOYEEIDISNULL.getReason(), ErrorStatus.EMPLOYEEIDISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
		if (employeeRepository.findById(employeeId).isEmpty()) {
			throw new EmployeeException(ErrorStatus.EMPLOYEEIDDONOTEXIST.getValue(),
					ErrorStatus.EMPLOYEEIDDONOTEXIST.getReason(), ErrorStatus.EMPLOYEEIDDONOTEXIST.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
	}
	
	private void validatePageAndSize(Integer page, Integer size) {
		
		if(page==null || size==null)
		{
			throw new EmployeeException(ErrorStatus.EMPLOYEEPAGINATIONPAGEORSIZEISNULL.getValue(),
					ErrorStatus.EMPLOYEEPAGINATIONPAGEORSIZEISNULL.getReason(),
					ErrorStatus.EMPLOYEEPAGINATIONPAGEORSIZEISNULL.getDescription(), HttpStatus.BAD_REQUEST.value());
		}
		
		if(page<0)
		{
			throw new EmployeeException(ErrorStatus.EMPLOYEEPAGINATIONNEGATIVEPAGENUMBER.getValue(),
					ErrorStatus.EMPLOYEEPAGINATIONNEGATIVEPAGENUMBER.getReason(),
					ErrorStatus.EMPLOYEEPAGINATIONNEGATIVEPAGENUMBER.getDescription(), HttpStatus.BAD_REQUEST.value());
		}
		
		if(size<1 || size>100)
		{
			throw new EmployeeException(ErrorStatus.EMPLOYEEPAGINATIONINVALIDPAGESIZE.getValue(),
					ErrorStatus.EMPLOYEEPAGINATIONINVALIDPAGESIZE.getReason(),
					ErrorStatus.EMPLOYEEPAGINATIONINVALIDPAGESIZE.getDescription(), HttpStatus.BAD_REQUEST.value());
		}
	}

	private EmployeeResponse mapToResponse(EmployeeDTO emp) {
		EmployeeResponse response = new EmployeeResponse();
		response.setEmployeeId(emp.getEmployeeId());
		response.setEmployeeCode(emp.getEmployeeCode());
		response.setEmployeeName(emp.getEmployeeName());
		response.setEmployeeEmailId(emp.getEmployeeEmail());
		response.setEmployeePhoneNumber(emp.getEmployeePhoneNumber());
		response.setEmployeeDesignation(emp.getEmployeeDesignation());
		response.setEmployeeSalary(emp.getEmployeeSalary());
		response.setEmployeeStatus(emp.getEmployeeStatus().toString());
		response.setEmployeeJoiningDate(emp.getEmployeeJoiningDate());
		response.setEmployeeExitDate(emp.getEmployeeExitDate());
		response.setEmployeeCreatedAt(emp.getEmployeeCreatedAt());
		response.setEmployeeUpdatedAt(emp.getEmployeeUpdatedAt());

		if (emp.getDepartment() != null) {
			response.setEmployeeDepartment(emp.getDepartment().getDepartmentName());
		}
		return response;
	}
}
