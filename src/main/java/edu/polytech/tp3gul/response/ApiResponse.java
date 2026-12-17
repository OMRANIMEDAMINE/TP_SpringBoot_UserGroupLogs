
package edu.polytech.tp3gul.response;

import java.util.List;

public class ApiResponse<T> {

    private String status;
    private String message;
    private T data;
    private List<ApiError> errors;

    public ApiResponse() {
    }

    public ApiResponse(String status, String message,
                       T data, List<ApiError> errors) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.errors = errors;
    }

    // Response SUCCESS
    public static <T> ApiResponse<T> success(
            String message, T data) {

        return new ApiResponse<>(
                "success",
                message,
                data,
                null
        );
    }

    // Response ERROR
    public static <T> ApiResponse<T> error(
            String message, List<ApiError> errors) {

        return new ApiResponse<>(
                "error",
                message,
                null,
                errors
        );
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public List<ApiError> getErrors() {
        return errors;
    }

    public void setErrors(List<ApiError> errors) {
        this.errors = errors;
    }
}
