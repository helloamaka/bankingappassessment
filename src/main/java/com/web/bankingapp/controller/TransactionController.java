package com.web.bankingapp.controller;

import com.web.bankingapp.data.deposit.DepositRequest;
import com.web.bankingapp.data.generic.BankingAppResponse;
import com.web.bankingapp.data.withdrawal.WithdrawalRequest;
import com.web.bankingapp.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<BankingAppResponse> deposit(@RequestBody DepositRequest depositRequest, Principal principal) {
        try{
            return new ResponseEntity<>(transactionService.depositFunds(depositRequest, principal), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(BankingAppResponse.builder()
                    .responseCode(HttpStatus.BAD_REQUEST.value())
                    .success(false)
                    .message(e.getMessage())
                    .build(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/withdrawal")
    public ResponseEntity<BankingAppResponse> withdraw(@RequestBody WithdrawalRequest withdrawalRequest, Principal principal) {
        try{
            return new ResponseEntity<>(transactionService.withdrawFunds(withdrawalRequest, principal), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(BankingAppResponse.builder()
                    .responseCode(HttpStatus.BAD_REQUEST.value())
                    .success(false)
                    .message(e.getMessage())
                    .build(), HttpStatus.BAD_REQUEST);
        }
    }
}
