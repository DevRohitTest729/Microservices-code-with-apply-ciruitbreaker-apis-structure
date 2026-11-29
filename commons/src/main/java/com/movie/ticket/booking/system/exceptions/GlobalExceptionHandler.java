package com.movie.ticket.booking.system.exceptions;

import com.movie.ticket.booking.system.constants.LoggerConstants;
import com.movie.ticket.booking.system.dtos.CustomErrorResponse;
import com.sun.jdi.Method;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public CustomErrorResponse methodArgumentNotValidExpenctionHandler(MethodArgumentNotValidException methodArgumentNotValidException) {
        log.info(LoggerConstants.ENTERED_CONTROLLER_MESSAGE.getValue(), "methodArgumentNotValidExpenctionHandler", this.getClass(), methodArgumentNotValidException.getAllErrors().toString());
        List<ObjectError> allErrors = methodArgumentNotValidException.getBindingResult().getAllErrors();
        System.out.println(allErrors);
        CustomErrorResponse customErrorResponse = new CustomErrorResponse(
                 allErrors.stream().map(er -> er.getDefaultMessage()).toList()
                , HttpStatus.BAD_REQUEST.getReasonPhrase());
        return customErrorResponse;
    }

//    HttpMessageNotReadableException

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public CustomErrorResponse httpMessageNotReadableExceptionHandler(HttpMessageNotReadableException ex) {
        log.info(LoggerConstants.ENTERED_CONTROLLER_MESSAGE.getValue(), "HttpMessageNotReadableException", this.getClass(), ex.getMessage());

//        System.out.println(allErrors);
        CustomErrorResponse customErrorResponse = new CustomErrorResponse(
                List.of(ex.getMessage(),"Amount Format is not Correct  invalid number 00.00")
                , HttpStatus.BAD_REQUEST.getReasonPhrase());
        return customErrorResponse;
    }
}
