package com.project.employee.exception;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DepartmentException extends RuntimeException{

private static final long serialVersionUID = 1L;
	
	private int code;
	private String reason;
	private String message;
	private int status;
	private String referenceError = "string";

	@JsonProperty("@type")
	private String type = "string";

	@JsonProperty("@baseType")
	private String baseType = "string";

	@JsonProperty("@schemaLocation")
	private String schemaLocation = "string";

	public DepartmentException(int code, String reason, String message, int status) {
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

	public String getReferenceError() {
		return referenceError;
	}

	public void setReferenceError(String referenceError) {
		this.referenceError = referenceError;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getBaseType() {
		return baseType;
	}

	public void setBaseType(String baseType) {
		this.baseType = baseType;
	}

	public String getSchemaLocation() {
		return schemaLocation;
	}

	public void setSchemaLocation(String schemaLocation) {
		this.schemaLocation = schemaLocation;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public DepartmentException() {
		super();
	}

	public DepartmentException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public DepartmentException(String message, Throwable cause) {
		super(message, cause);
	}

	public DepartmentException(String message) {
		super(message);
	}

	public DepartmentException(Throwable cause) {
		super(cause);
	}
}
