package com.web.bankingapp.controller;

import com.web.bankingapp.data.generic.BankingAppResponse;
import com.web.bankingapp.data.user.create.CreateBankUserRequest;
import com.web.bankingapp.data.user.create.CreateUserResponse;
import com.web.bankingapp.data.user.login.LoginRequest;
import com.web.bankingapp.data.user.login.LoginResponse;
import com.web.bankingapp.exception.AccountNameAlreadyExistsException;
import com.web.bankingapp.exception.InvalidAmountException;
import com.web.bankingapp.service.BankUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class BankUserController {

    @Autowired
    private BankUserService bankUserService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try{
            return new ResponseEntity<>(bankUserService.authenticate(loginRequest), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(BankingAppResponse.builder()
                    .responseCode(HttpStatus.BAD_REQUEST.value())
                    .success(false)
                    .message(e.getMessage())
                    .build(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/create_account")
    public ResponseEntity<BankingAppResponse> create(@RequestBody CreateBankUserRequest createBankUserRequest) {
        try {
            return new ResponseEntity<>(bankUserService.createUserAccount(createBankUserRequest), HttpStatus.CREATED);
        } catch (AccountNameAlreadyExistsException | InvalidAmountException e) {
            return new ResponseEntity<>(BankingAppResponse.builder()
                    .responseCode(HttpStatus.BAD_REQUEST.value())
                    .success(false)
                    .message(e.getMessage())
                    .build(), HttpStatus.BAD_REQUEST);
        }
    }
}
