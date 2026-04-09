package ss4_day2.ex2.exception;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public enum ErrorCode {
    EMPLOYEE_NOT_FOUND(404, "Employee not found"),
    INVALID_INPUT(400, "Invalid input data"),
    INTERNAL_SERVER_ERROR(500, "Internal server error");

    int code;
    String message;
}
