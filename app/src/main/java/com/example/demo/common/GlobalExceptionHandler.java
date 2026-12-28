package com.example.demo.common;

import com.example.demo.common.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400 Validation Error
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handlerException(MethodArgumentNotValidException e){
        String message = e.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                body(ApiResponse.fail(message, "VALIDATION_ERROR"));
    }

    // 403 Forbidden
    @ExceptionHandler(NoAuthorityException.class)
    public ResponseEntity<ApiResponse<Void>> handlerException(NoAuthorityException e){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).
                body(ApiResponse.fail(e.getMessage(), "FORBIDDEN"));
    }

    // 404 Not Found
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handlerException(NotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).
                body(ApiResponse.fail(e.getMessage(), "NOT_FOUND"));
    }

    // 409 Conflict
    @ExceptionHandler(DuplicationException.class)
    public ResponseEntity<ApiResponse<Void>> handlerException(DuplicationException e){
        return ResponseEntity.status(HttpStatus.CONFLICT).
                body(ApiResponse.fail(e.getMessage(), "DUPLICATE"));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadCredentials(BadCredentialsException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponse.fail("이메일 또는 비밀번호가 올바르지 않습니다.", "UNAUTHORIZED"));
    }

}
