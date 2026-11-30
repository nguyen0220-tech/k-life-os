package kr.ac.catholic.klifeos.infrastructure.exception;

import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.core.exception.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    //check input
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(
            MethodArgumentNotValidException exception,
            WebRequest request) {

        String errorMessage = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(FieldError::getDefaultMessage)
                .orElse("입력값이 올바르지 않습니다.");

        ApiResponse<Void> apiError = ApiResponse.exception(
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                errorMessage,
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFoundException(ResourceNotFoundException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                "데이터가 없음: " + e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception);
    }

    //400
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadRequestException(BadRequestException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgumentException(IllegalArgumentException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.BAD_REQUEST.value(),
                "INVALID_INPUT",
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalStateException(IllegalStateException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.BAD_REQUEST.value(),
                "INVALID_STATE",
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception);
    }

    // 403
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccessDeniedException(AccessDeniedException ex, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.FORBIDDEN.value(),
                HttpStatus.FORBIDDEN.getReasonPhrase(),
                "접근 권한이 없음: " + ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(exception);
    }

    @ExceptionHandler(VerifyOtpFailureException.class)
    public ResponseEntity<ApiResponse<Void>> handleVerifyOtpFailureException(VerifyOtpFailureException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.FORBIDDEN.value(),
                HttpStatus.FORBIDDEN.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(exception);
    }

    @ExceptionHandler(AccountInactiveException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccountInactiveException(AccountInactiveException ex, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.UNAUTHORIZED.value(),
                HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.LOCKED).body(exception);
    }

    @ExceptionHandler(AccountBlockedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccountLockedException(AccountBlockedException ex, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.LOCKED.value(),
                HttpStatus.LOCKED.getReasonPhrase(),
                ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.LOCKED).body(exception);
    }

    //login
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidCredentialsException(InvalidCredentialsException ex, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.UNAUTHORIZED.value(),
                HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(exception);
    }

    // session/jwt invalid
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Void>> handlerAuthException(AuthenticationException e, WebRequest request) {

        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.UNAUTHORIZED.value(),
                HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                "인증 오류: " + e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(exception);
    }

    // 409
    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> handleAlreadyExistsException(AlreadyExistsException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                "중복된 데이터: " + e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception);
    }

    @ExceptionHandler(TimetablePeriodOverlapException.class)
    public ResponseEntity<ApiResponse<Void>> handleTimetablePeriodOverlapException(TimetablePeriodOverlapException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.CONFLICT.value(),
                "TIMETABLE_" + HttpStatus.CONFLICT.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception);
    }

    @ExceptionHandler(ConcurrentOperationException.class)
    public ResponseEntity<ApiResponse<Void>> handleConcurrentOperationException(ConcurrentOperationException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.CONFLICT.value(),
                "CONCURRENT_OPERATION_" + HttpStatus.CONFLICT.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception);
    }

    @ExceptionHandler(AccountLinkRequiredException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccountLinkRequiredException(AccountLinkRequiredException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.CONFLICT.value(),
                "ACCOUNT_LINK_REQUIRED_" + HttpStatus.CONFLICT.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception);
    }

    //DB Constraint
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrity(DataIntegrityViolationException e, WebRequest request) {
        String message = "데이터 제약 조건 오류";
        String detail = e.getMostSpecificCause().getMessage();

        if (detail.contains("uni_username")) message = "사용중인 아이디입니다.";
        else if (detail.contains("uni_email")) message = "사용중인 이메일입니다.";
        else if (detail.contains("uni_phone")) message = "사용중인 휴대폰입니다.";

        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                message,
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception);
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ApiResponse<Void>> handleMaxUploadSizeExceededException(MaxUploadSizeExceededException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.REQUEST_HEADER_FIELDS_TOO_LARGE.value(),
                HttpStatus.REQUEST_HEADER_FIELDS_TOO_LARGE.getReasonPhrase(),
                e.getMessage() + " 파일 크기 (2MB 이하)",
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.REQUEST_HEADER_FIELDS_TOO_LARGE).body(exception);
    }

    @ExceptionHandler(UnsupportedFileException.class)
    public ResponseEntity<ApiResponse<Void>> handleMaxUploadSizeExceededException(UnsupportedFileException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.UNSUPPORTED_MEDIA_TYPE.value(),
                HttpStatus.UNSUPPORTED_MEDIA_TYPE.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.REQUEST_HEADER_FIELDS_TOO_LARGE).body(exception);
    }


    // format JSON error,not body...
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleHttpMessageNotReadable(HttpMessageNotReadableException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "잘못된 요청 데이터 형식입니다." + e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception);
    }

    @ExceptionHandler(TooManyRequestsException.class)
    public ResponseEntity<ApiResponse<Void>> handleTooManyRequests(TooManyRequestsException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.TOO_MANY_REQUESTS.value(), HttpStatus.TOO_MANY_REQUESTS.getReasonPhrase(),
                e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(exception);
    }

    // HTTP Method (ex: API is POST but call GET)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodNotSupported(HttpRequestMethodNotSupportedException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.METHOD_NOT_ALLOWED.value(),
                HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase(),
                "지원하지 않는 HTTP 메서드입니다." + e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(exception);
    }

    @ExceptionHandler(UnsupportedStrategyException.class)
    public ResponseEntity<ApiResponse<Void>> nullPointerException(UnsupportedStrategyException e, WebRequest request) {
        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.BAD_REQUEST.value(),
                "UNSUPPORTED_OPTION",
                "지원하지 않는 방식입니다." + e.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception);
    }

    // General
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handlerGeneralException(Exception e, WebRequest request) {
        log.error("Internal Server Error: ", e);

        ApiResponse<Void> exception = ApiResponse.exception(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                "서버 내부 오류가 발생했습니다. 관리자에게 문의하세요.",
                request.getDescription(false).replace("uri=", "")
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exception);
    }
}