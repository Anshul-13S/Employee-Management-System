package com.project.employee.exception;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.project.employee.controller.DepartmentController;
import com.project.employee.model.DepartmentErrorResponse;
import com.project.employee.model.ErrorStatus;

@ControllerAdvice(assignableTypes = DepartmentController.class)
public class DepartmentExceptionHandler extends ResponseEntityExceptionHandler{

	private static final Logger log = LoggerFactory.getLogger(DepartmentExceptionHandler.class);

    private static final Map<Integer, HttpStatus> STATUS_MAPPING = Map.ofEntries(
            Map.entry(ErrorStatus.DEPARTMENTIDDONOTEXIST.getValue(), HttpStatus.NOT_FOUND),
            Map.entry(ErrorStatus.DEPARTMENTIDISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTCODENOTUNIQUE.getValue(), HttpStatus.CONFLICT),
            Map.entry(ErrorStatus.DEPARTMENTCODEISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTNAMEISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTNAMENOTUNIQUE.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTNAMENOTEXISTS.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTMINSALARYISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTMAXSALARYISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTREQUESTVALIDATIONERROR.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTSEARCHKEYISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTSEARCHKEYTOOLONG.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTPAGINATIONPAGEORSIZEISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTPAGINATIONNEGATIVEPAGENUMBER.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.DEPARTMENTPAGINATIONINVALIDPAGESIZE.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.SOMETHINGWENTWRONG.getValue(), HttpStatus.INTERNAL_SERVER_ERROR)
    );

    @ExceptionHandler(DepartmentException.class)
    public ResponseEntity<DepartmentErrorResponse> handleEmployeeException(DepartmentException ex) {
    	HttpStatus status = STATUS_MAPPING.getOrDefault(ex.getCode(), HttpStatus.INTERNAL_SERVER_ERROR);

    	DepartmentErrorResponse errorResponse = new DepartmentErrorResponse(
                ex.getCode(),
                ex.getReason(),
                ex.getMessage(),
                status.value()
        );

        if (status.is5xxServerError()) {
            log.error("Server error [code={}, status={}]: {}", ex.getCode(), status.value(), ex.getMessage(), ex);
        } else {
            log.warn("Validation/client error [code={}, status={}]: {}", ex.getCode(), status.value(), ex.getMessage(),ex);
        }
        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<DepartmentErrorResponse> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String message = "Invalid value '" + ex.getValue() + "' for parameter '" + ex.getName() + "'";
        log.warn("Argument type mismatch: {}", message);

        DepartmentErrorResponse response = new DepartmentErrorResponse(
                ErrorStatus.EMPLOYEEIDISNULL.getValue(),
                "Invalid Parameter Type",
                message,
                HttpStatus.BAD_REQUEST.value()
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
            HttpRequestMethodNotSupportedException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        log.warn("HTTP method not supported: {}", ex.getMessage());

        DepartmentErrorResponse response = new DepartmentErrorResponse(
                ErrorStatus.SOMETHINGWENTWRONG.getValue(),
                "Method Not Allowed",
                ex.getMessage(),
                HttpStatus.METHOD_NOT_ALLOWED.value()
        );
        return new ResponseEntity<>(response, headers, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<DepartmentErrorResponse> handleGenericException(Exception ex) {
        ErrorStatus fallback = ErrorStatus.SOMETHINGWENTWRONG;
        log.error("Unhandled exception occurred", ex);

        DepartmentErrorResponse response = new DepartmentErrorResponse(
                fallback.getValue(),
                fallback.getDescription(),
                fallback.getReason(),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
