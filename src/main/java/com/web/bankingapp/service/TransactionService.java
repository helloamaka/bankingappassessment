package com.web.bankingapp.service;

import com.web.bankingapp.data.deposit.DepositRequest;
import com.web.bankingapp.data.generic.BankingAppResponse;
import com.web.bankingapp.data.user.create.BankUser;
import com.web.bankingapp.data.withdrawal.WithdrawalRequest;
import com.web.bankingapp.repository.BankingAppRepository;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
public class TransactionService {
    @Autowired
    private BankingAppRepository bankingAppRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private Logger logger = LoggerFactory.getLogger(TransactionService.class);

    public BankingAppResponse depositFunds(DepositRequest depositRequest, Principal principal) throws BadRequestException {
        BankUser user = validateUserData(depositRequest.getAmount(), depositRequest.getAccountNumber(), principal);
        user.setBalance(user.getBalance() + depositRequest.getAmount());
        bankingAppRepository.update(user);
        return BankingAppResponse.builder()
                .responseCode(HttpStatus.CREATED.value())
                .success(true)
                .message("Funds deposited successfully. Balance is " + user.getBalance())
                .build();
    }

    public BankingAppResponse withdrawFunds(WithdrawalRequest withdrawalRequest, Principal principal) throws BadRequestException {
        BankUser user = validateUserData(withdrawalRequest.getWithdrawnAmount(), withdrawalRequest.getAccountNumber(), principal);
        authenticateTransaction(withdrawalRequest.getAccountPassword(), user.getPassword());
        user.setBalance(user.getBalance() - withdrawalRequest.getWithdrawnAmount());
        bankingAppRepository.update(user);
        return BankingAppResponse.builder()
                .responseCode(HttpStatus.CREATED.value())
                .success(true)
                .message("Funds withdrawn successfully. Balance is " + user.getBalance())
                .build();
    }

    private BankUser validateUserData(double amount, String userAccount, Principal principal) throws BadRequestException {
        String accountNumber = principal.getName();
        validateAmount(amount);
        BankUser user = bankingAppRepository.findByAccountNumber(userAccount);

        if(user == null){
            throw new BadRequestException("Account does not exist");
        }

        if(!accountNumber.equals(userAccount)){
            throw new BadRequestException("Invalid account number");
        }

//        logger.info("User: {}", user);
        logger.info("All accounts: {}", bankingAppRepository.findAll());

        return user;
    }


    private void validateAmount(double amount) throws BadRequestException {
        if(amount < 1.00 || amount > 1000000.00){
            throw new BadRequestException("Amount must be between 1 and 1000000.00");
        }
    }

    private void authenticateTransaction(String password, String userPassword) throws BadRequestException {
        if(!passwordEncoder.matches(password, userPassword)){
            throw new BadRequestException("Incorrect password. Withdrawal cannot be authorized");
        }
    }
}
