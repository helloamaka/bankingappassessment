package com.web.bankingapp.controller;

import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    @GetMapping("/account_info/{accountNumber}")
    public String getAccountInfo(@PathVariable String accountNumber, String accountPassword, Principal principal) {
        return "hello";
    }

    @GetMapping("/account_statement/{accountNumber}")
    public void withdraw(@PathVariable String accountNumber, String accountPassword) {
    }
}
