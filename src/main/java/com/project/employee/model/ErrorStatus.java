package com.project.employee.model;

public enum ErrorStatus {

	EMPLOYEEIDDONOTEXIST(1,"EmployeeId Does Not Exist", "Please Provide Valid EmployeeId"),
	EMPLOYEEIDISNULL(2,"EmployeeId Is Null or Empty", "Please Provide EmployeeId"),
	EMPLOYEECODENOTUNIQUE(3,"EmployeeCode Already Exists", "Please Provide Valid EmployeeCode"),
	EMPLOYEECODEISNULL(4,"EmployeeCode Is Null or Empty", "Please Provide EmployeeCode"),
	EMPLOYEENAMEISNULL(5,"EmployeeName Is Null or Empty", "Please Provide EmployeeName"),
	EMPLOYEEEMAILIDISNULL(6,"EmployeeEmailId Is Null or Empty", "Please Provide EmployeeEmailId"),
	EMPLOYEEEMAILIDEXISTS(7,"EmployeeEmailId Already Exists", "Please Provide EmployeeEmailId"),
	EMPLOYEEEMAILIDISINVALID(8,"EmployeeEmailId Is Invalid", "Please Provide EmployeeEmailId That Should Contain @"),
	EMPLOYEEPHONENOISINVALID(9,"EmployeePhoneNumber Is Invalid", "Please Provide Valid EmployeePhoneNumber With 10 Digits Only"),
	EMPLOYEEDESIGNATIONISNULL(10,"EmployeeDesignation Is Null or Empty", "Please Provide EmployeeDesignation"),
	EMPLOYEESALARYISNULL(11,"EmployeeSalary Is Null or Empty", "Please Provide EmployeeSalary"),
	EMPLOYEEDEPARTMENTISNULL(12,"EmployeeDepartment Is Null or Empty", "Please Provide EmployeeDepartment"),
	EMPLOYEEDEPARTMENTISINVALID(13,"EmployeeDepartment Is Invalid", "EmployeeDepartment Can Only Be IT,HR,SALES"),
	EMPLOYEEEXITDATEISINVALID(14,"EmployeeExitDate Is Invalid", "EmployeeExitDate Can Not Be Before The Joining Date"),
	EMPLOYEEREQUESTVALIDATIONERROR(15,"EmployeeRequest Is Invalid", "Please Provide Valid EmployeeRequest"),
	EMPLOYEESEARCHKEYISNULL(26, "EmployeeSearchKey Is Null or Empty", "Please Provide EmployeeSearchKey"),
	DEPARTMENTIDDONOTEXIST(16,"DepartmentId Does Not Exist", "Please Provide Valid DepartmentId"),
	DEPARTMENTIDISNULL(17,"DepartmentId Is Null or Empty", "Please Provide DepartmentId"),
	DEPARTMENTCODENOTUNIQUE(18,"DepartmentCode Already Exists", "Please Provide Valid DepartmentCode"),
	DEPARTMENTCODEISNULL(19,"DepartmentCode Is Null or Empty", "Please Provide DepartmentCode"),
	DEPARTMENTNAMEISNULL(20,"DepartmentName Is Null or Empty", "Please Provide DepartmentName"),
	DEPARTMENTNAMENOTUNIQUE(21,"DepartmentName Already Exists", "Please Provide Valid DepartmentName"),
	DEPARTMENTNAMENOTEXISTS(22,"DepartmentName Does Not Exists", "Please Provide Valid DepartmentName"),
	DEPARTMENTMINSALARYISNULL(23,"DepartmentMinSalary Is Null or Empty", "Please Provide DepartmentMinSalary"),
	DEPARTMENTMAXSALARYISNULL(24,"DepartmentMaxSalary Is Null or Empty", "Please Provide DepartmentMaxSalary"),
    DEPARTMENTREQUESTVALIDATIONERROR(25,"DepartmentRequest Is Invalid", "Please Provide Valid DepartmentRequest"),
    DEPARTMENTSEARCHKEYISNULL(27, "DepartmentSearchKey Is Null or Empty", "Please Provide DepartmentSearchKey"),
    EMPLOYEESEARCHKEYTOOLONG(28, "EmployeeSearchKey Too Long", "EmployeeSearchKey Cannot Exceed 100 Characters"),
    DEPARTMENTSEARCHKEYTOOLONG(29, "DepartmentSearchKey Too Long", "DepartmentSearchKey Cannot Exceed 100 Characters"),
    EMPLOYEEPAGINATIONPAGEORSIZEISNULL(30, "Required Pagination Parameters Is Null or Empty", "Please Provide Page And Size"),
    EMPLOYEEPAGINATIONNEGATIVEPAGENUMBER(31, "Page Number Is Invalid", "Page Number Can Not Be Less Than 0"),
    EMPLOYEEPAGINATIONINVALIDPAGESIZE(32, "Page Size Is Invalid", "Page Size Should Be Between 1 To 100"),
    DEPARTMENTPAGINATIONPAGEORSIZEISNULL(33, "Required Pagination Parameters Is Null or Empty", "Please Provide Page And Size"),
    DEPARTMENTPAGINATIONNEGATIVEPAGENUMBER(34, "Page Number Is Invalid", "Page Number Can Not Be Less Than 0"),
    DEPARTMENTPAGINATIONINVALIDPAGESIZE(35, "Page Size Is Invalid", "Page Size Should Be Between 1 To 100"),
	SOMETHINGWENTWRONG(50,"Something went wrong", "Please try again or connect with the support team");
	
	private int value;
	private String description;
	private String reason;
	
	private ErrorStatus(int value, String description, String reason) {
		this.value = value;
		this.description = description;
		this.reason = reason;
	}

	public int getValue() {
		return value;
	}

	public String getDescription() {
		return description;
	}

	public String getReason() {
		return reason;
	}
}
