package com.web.bankingapp.exception;

public class AccountNameAlreadyExistsException extends Exception{
    public AccountNameAlreadyExistsException(String message) {
        super(message);
    }

}
