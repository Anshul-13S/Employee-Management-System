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

import com.project.employee.controller.EmployeeController;
import com.project.employee.model.EmployeeErrorResponse;
import com.project.employee.model.ErrorStatus;

@ControllerAdvice(assignableTypes = EmployeeController.class)
public class EmployeeExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(EmployeeExceptionHandler.class);

    private static final Map<Integer, HttpStatus> STATUS_MAPPING = Map.ofEntries(
            Map.entry(ErrorStatus.EMPLOYEEIDDONOTEXIST.getValue(), HttpStatus.NOT_FOUND),
            Map.entry(ErrorStatus.EMPLOYEEIDISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEECODENOTUNIQUE.getValue(), HttpStatus.CONFLICT),
            Map.entry(ErrorStatus.EMPLOYEECODEISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEENAMEISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEEMAILIDISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEEMAILIDEXISTS.getValue(), HttpStatus.CONFLICT),
            Map.entry(ErrorStatus.EMPLOYEEEMAILIDISINVALID.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEPHONENOISINVALID.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEDESIGNATIONISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEESALARYISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEDEPARTMENTISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEDEPARTMENTISINVALID.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEEXITDATEISINVALID.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEREQUESTVALIDATIONERROR.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEESEARCHKEYISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEESEARCHKEYTOOLONG.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEPAGINATIONPAGEORSIZEISNULL.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEPAGINATIONNEGATIVEPAGENUMBER.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.EMPLOYEEPAGINATIONINVALIDPAGESIZE.getValue(), HttpStatus.BAD_REQUEST),
            Map.entry(ErrorStatus.SOMETHINGWENTWRONG.getValue(), HttpStatus.INTERNAL_SERVER_ERROR)
    );

    @ExceptionHandler(EmployeeException.class)
    public ResponseEntity<EmployeeErrorResponse> handleEmployeeException(EmployeeException ex) {
    	HttpStatus status = STATUS_MAPPING.getOrDefault(ex.getCode(), HttpStatus.INTERNAL_SERVER_ERROR);

        EmployeeErrorResponse errorResponse = new EmployeeErrorResponse(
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
    public ResponseEntity<EmployeeErrorResponse> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String message = "Invalid value '" + ex.getValue() + "' for parameter '" + ex.getName() + "'";
        log.warn("Argument type mismatch: {}", message);

        EmployeeErrorResponse response = new EmployeeErrorResponse(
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

        EmployeeErrorResponse response = new EmployeeErrorResponse(
                ErrorStatus.SOMETHINGWENTWRONG.getValue(),
                "Method Not Allowed",
                ex.getMessage(),
                HttpStatus.METHOD_NOT_ALLOWED.value()
        );
        return new ResponseEntity<>(response, headers, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<EmployeeErrorResponse> handleGenericException(Exception ex) {
        ErrorStatus fallback = ErrorStatus.SOMETHINGWENTWRONG;
        log.error("Unhandled exception occurred", ex);

        EmployeeErrorResponse response = new EmployeeErrorResponse(
                fallback.getValue(),
                fallback.getDescription(),
                fallback.getReason(),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
