package com.payment.transaction.svcs.api;

import com.payment.transaction.svcs.api.model.RestResponse;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.View;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final View error;

    public GlobalExceptionHandler(View error) {
        this.error = error;
    }

    @ExceptionHandler(value = {MethodArgumentNotValidException.class})
    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public RestResponse handle(MethodArgumentNotValidException e) throws IOException{
        List<FieldError> errors = e.getBindingResult().getFieldErrors();
        List<String> messages = errors.stream().map(error -> error.getDefaultMessage()).sorted().collect(Collectors.toList());
        return new RestResponse<>("PAY01",String.join(",",messages));
    }

}
