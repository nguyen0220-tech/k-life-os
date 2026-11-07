package kr.ac.catholic.klifeos.adapter.in.shared;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ApiResponse<T> {
    LocalDateTime timestamp;
    private int status;
    private boolean success;
    private String code;
    private String message;
    private String path;
    private T data;

    //response for RestAPI
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(
                LocalDateTime.now(), HttpStatus.OK.value(), true, HttpStatus.OK.getReasonPhrase(),
                message, null, data);
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(
                LocalDateTime.now(), HttpStatus.OK.value(), true, HttpStatus.OK.getReasonPhrase(),
                message, null, null);
    }

    //void method
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(
                LocalDateTime.now(), HttpStatus.CREATED.value(), true, HttpStatus.CREATED.getReasonPhrase(),
                null, null, null);
    }

    public static <T> ApiResponse<T> fail(int status, String code, String message) {
        return new ApiResponse<>(LocalDateTime.now(), status, false, code, message, null, null);
    }

    //response for exception
    public static <T> ApiResponse<T> exception(int status, String code, String message, String path) {
        return new ApiResponse<>(
                LocalDateTime.now(), status, false,
                code, message, path, null);
    }

    public static <T> ApiResponse<T> exception(int status, String code, String message, String path, T data) {
        return new ApiResponse<>(
                LocalDateTime.now(), status, false
                , code, message, path, data);
    }
}