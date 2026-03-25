package co.istadhour.a01m1springwebmvc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;

@RestControllerAdvice
public class AppGlobalExceptionHandler<RestErrorResponse> {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<RestErrorResponse> handleService(ResponseStatusException e) {

        RestErrorResponse restErrorResponse = RestErrorResponse.builder()
                .message("Business logic error, please check")
                .code(e.getStatusCode().value())
                .status(e.getStatusCode().toString())
                .timestamp(Instant.now())
                .errorDetail(e.getReason())
                .build();

        return new ResponseEntity<>(restErrorResponse, e.getStatusCode());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public RestErrorResponse handleValidation(MethodArgumentNotValidException e) {
        // continue your logic here
        return RestErrorResponse.builder()
                .message("Validation error")
                .code(HttpStatus.BAD_REQUEST.value())
                .status(HttpStatus.BAD_REQUEST.toString())
                .timestamp(Instant.now())
                .errorDetail(e.getMessage())
                .build();
    }
}