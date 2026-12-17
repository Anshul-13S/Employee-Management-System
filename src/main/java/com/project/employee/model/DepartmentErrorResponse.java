package com.project.employee.model;

public class DepartmentErrorResponse {

	private int code;
	private String reason;
	private String message;
	private int status;
	
	public DepartmentErrorResponse(int code, String reason, String message, int status) {
		super();
		this.code = code;
		this.reason = reason;
		this.message = message;
		this.status = status;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
