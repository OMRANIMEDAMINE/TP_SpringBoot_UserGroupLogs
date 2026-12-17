package edu.polytech.tp_springboot_usergrouplogs.DTO;



import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Collections;
import java.util.List;

@JsonInclude(JsonInclude.Include.ALWAYS)
public class MyApiResponse<T> {

    private String status;          // "success" or "error"
    private String message;
    private T data;
    private List<String> errors;

    private MyApiResponse(String status, String message, T data, List<String> errors) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.errors = errors;
    }

    public static <T> MyApiResponse<T> success(String message, T data) {
        return new MyApiResponse<>("success", message, data, Collections.emptyList());
    }

    public static <T> MyApiResponse<T> error(String message, List<String> errors) {
        return new MyApiResponse<>("error", message, null, errors);
    }

    // getters
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public List<String> getErrors() { return errors; }
}