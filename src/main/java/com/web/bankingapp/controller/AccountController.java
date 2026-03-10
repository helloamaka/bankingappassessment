package com.web.bankingapp.controller;

import com.web.bankingapp.data.generic.BankingAppResponse;
import com.web.bankingapp.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @GetMapping("/account_info/{accountNumber}")
    public ResponseEntity<?> getAccountInfo(@PathVariable String accountNumber, Principal principal) {
        try {
            return new ResponseEntity<>(accountService.fetchAccountInfo(accountNumber), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(BankingAppResponse.builder()
                    .responseCode(HttpStatus.BAD_REQUEST.value())
                    .success(false)
                    .message(e.getMessage())
                    .build(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/account_statement/{accountNumber}")
    public ResponseEntity<?> getStatement(@PathVariable String accountNumber) {
        try {
            return new ResponseEntity<>(accountService.fetchAccountStatement(accountNumber), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(BankingAppResponse.builder()
                    .responseCode(HttpStatus.BAD_REQUEST.value())
                    .success(false)
                    .message(e.getMessage())
                    .build(), HttpStatus.BAD_REQUEST);
        }
    }
}
