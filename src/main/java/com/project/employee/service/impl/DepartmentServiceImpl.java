package com.project.employee.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.project.employee.entity.DepartmentDTO;
import com.project.employee.exception.DepartmentException;
import com.project.employee.model.DepartmentRequest;
import com.project.employee.model.DepartmentResponse;
import com.project.employee.model.ErrorStatus;
import com.project.employee.repository.DepartmentRepository;
import com.project.employee.service.DepartmentService;
import com.project.employee.util.DepartmentValidator;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	private DepartmentRepository departmentRepository;

	private DepartmentValidator departmentValidator;

	public DepartmentServiceImpl(DepartmentRepository departmentRepository, DepartmentValidator departmentValidator) {
		super();
		this.departmentRepository = departmentRepository;
		this.departmentValidator = departmentValidator;
	}

	@Override
	public List<DepartmentResponse> getAllDepartments() {

		List<DepartmentResponse> departmentResponse = new ArrayList<>();

		List<DepartmentDTO> departmentDTO = departmentRepository.findAll();

		for (DepartmentDTO dep : departmentDTO) {
			DepartmentResponse response = mapToDepartmentResponse(dep);
			departmentResponse.add(response);
		}

		return departmentResponse;
	}

	@Override
	public DepartmentResponse getDepartmentByName(String departmentName) {
		if (departmentName == null || departmentName.isEmpty() || departmentName.isBlank()) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTNAMEISNULL.getValue(),
					ErrorStatus.DEPARTMENTNAMEISNULL.getReason(), ErrorStatus.DEPARTMENTNAMEISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}

		DepartmentDTO response = departmentRepository.findByDepartmentName(departmentName);

		if (response == null) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTNAMENOTEXISTS.getValue(),
					ErrorStatus.DEPARTMENTNAMENOTEXISTS.getReason(),
					ErrorStatus.DEPARTMENTNAMENOTEXISTS.getDescription(), HttpStatus.NOT_FOUND.value());
		}
		return mapToDepartmentResponse(response);
	}

	@Override
	public List<DepartmentResponse> searchDepartments(String keyword) {

		if (keyword == null || keyword.isBlank()) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTSEARCHKEYISNULL.getValue(),
					ErrorStatus.DEPARTMENTSEARCHKEYISNULL.getReason(),
					ErrorStatus.DEPARTMENTSEARCHKEYISNULL.getDescription(), HttpStatus.BAD_REQUEST.value());
		}
		
		if(keyword.length()>100)
		{
			throw new DepartmentException(ErrorStatus.DEPARTMENTSEARCHKEYTOOLONG.getValue(),
					ErrorStatus.DEPARTMENTSEARCHKEYTOOLONG.getReason(),
					ErrorStatus.DEPARTMENTSEARCHKEYTOOLONG.getDescription(), HttpStatus.BAD_REQUEST.value());
		}

		List<DepartmentResponse> departmentResponseList = new ArrayList<>();

		List<DepartmentDTO> departmentDTOList = departmentRepository
				.findByDepartmentNameContainingIgnoreCaseOrDepartmentCodeContainingIgnoreCase(keyword, keyword);
		
		for(DepartmentDTO dto : departmentDTOList)
		{
			DepartmentResponse response = mapToDepartmentResponse(dto);
			
			departmentResponseList.add(response);
		}

		return departmentResponseList;
	}

	@Override
	public DepartmentResponse createDepartment(DepartmentRequest request) {

		departmentValidator.validateCreateDepartmentRequest(request);

		DepartmentDTO departmentDTO = new DepartmentDTO();
		departmentDTO.setDepartmentCode(request.getDepartmentCode());
		departmentDTO.setDepartmentName(request.getDepartmentName());
		departmentDTO.setDepartmentMinSalary(request.getDepartmentMinSalary());
		departmentDTO.setDepartmentMaxSalary(request.getDepartmentMaxSalary());
		departmentDTO.setDepartmentCreatedAt(LocalDateTime.now());
		departmentDTO.setDepartmentUpdatedAt(LocalDateTime.now());

		departmentRepository.save(departmentDTO);

		return mapToDepartmentResponse(departmentDTO);
	}

	@Override
	public void updateDepartment(DepartmentRequest request, Long departmentId) {

		checkDepartmentIdAndValidate(departmentId);

		departmentValidator.validateUpdateDepartmentRequest(request, departmentId);

		DepartmentDTO departmentDTO = departmentRepository.findById(departmentId).get();
		departmentDTO.setDepartmentCode(request.getDepartmentCode());
		departmentDTO.setDepartmentName(request.getDepartmentName());
		departmentDTO.setDepartmentMinSalary(request.getDepartmentMinSalary());
		departmentDTO.setDepartmentMaxSalary(request.getDepartmentMaxSalary());
		departmentDTO.setDepartmentUpdatedAt(LocalDateTime.now());

		departmentRepository.save(departmentDTO);

	}

	@Override
	public void deleteDepartment(Long departmentId) {

		checkDepartmentIdAndValidate(departmentId);

		departmentRepository.deleteById(departmentId);
	}

	private void checkDepartmentIdAndValidate(Long departmentId) {

		if (departmentId == null) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTIDISNULL.getValue(),
					ErrorStatus.DEPARTMENTIDISNULL.getReason(), ErrorStatus.DEPARTMENTIDISNULL.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}

		if (departmentRepository.findById(departmentId).isEmpty()) {
			throw new DepartmentException(ErrorStatus.DEPARTMENTIDDONOTEXIST.getValue(),
					ErrorStatus.DEPARTMENTIDDONOTEXIST.getReason(), ErrorStatus.DEPARTMENTIDDONOTEXIST.getDescription(),
					HttpStatus.NOT_FOUND.value());
		}
	}

	private DepartmentResponse mapToDepartmentResponse(DepartmentDTO departmentDTO) {

		return new DepartmentResponse(departmentDTO.getDepartmentId(), departmentDTO.getDepartmentCode(),
				departmentDTO.getDepartmentName(), departmentDTO.getDepartmentMinSalary(),
				departmentDTO.getDepartmentMaxSalary(), departmentDTO.getActive(),
				departmentDTO.getDepartmentCreatedAt(), departmentDTO.getDepartmentUpdatedAt());
	}

}
