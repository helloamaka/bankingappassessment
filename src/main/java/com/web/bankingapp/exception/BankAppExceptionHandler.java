package com.web.bankingapp.exception;

import com.web.bankingapp.data.generic.BankingAppResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class BankAppExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    public BankingAppResponse globalExceptionHandlerForServerError(Exception ex) {
        return BankingAppResponse.builder()
                .responseCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .success(false)
                .message(ex.getMessage())
                .build();
    }

//    @ExceptionHandler(Exception.class)
//    @ResponseStatus(value = HttpStatus.UNAUTHORIZED)
//    public BankingAppResponse globalExceptionHandlerForUnauthorizedRequests(Exception ex) {
//        return BankingAppResponse.builder()
//                .responseCode(HttpStatus.UNAUTHORIZED.value())
//                .success(false)
//                .message(ex.getMessage())
//                .build();
//    }
}
