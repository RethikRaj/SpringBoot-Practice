package in.rethikraj.SpringBootCRUDdemo.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ValidationExceptionResponsedto extends ExceptionResponsedto{
    private Map<String, String> fieldErrors;

    public ValidationExceptionResponsedto(
            LocalDateTime timestamp, int statusCode, String error, String message, String path, Map<String, String> fieldErrors) {
        super(timestamp, statusCode, error, message, path);
        this.fieldErrors = fieldErrors;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(Map<String, String> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }
}
