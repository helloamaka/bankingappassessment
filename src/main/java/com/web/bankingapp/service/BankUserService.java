package com.web.bankingapp.service;

import com.web.bankingapp.data.generic.BankingAppResponse;
import com.web.bankingapp.data.user.create.BankUser;
import com.web.bankingapp.data.user.create.CreateBankUserRequest;
import com.web.bankingapp.data.user.login.LoginRequest;
import com.web.bankingapp.data.user.login.LoginResponse;
import com.web.bankingapp.exception.AccountNameAlreadyExistsException;
import com.web.bankingapp.exception.InvalidAmountException;
import com.web.bankingapp.repository.BankingAppRepository;
import com.web.bankingapp.security.jwt.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
public class BankUserService {
    @Autowired
    private BankingAppRepository bankingAppRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    JwtUtils jwtUtils;

    @Autowired
    AuthenticationManager authenticationManager;

    private Logger logger = LoggerFactory.getLogger(BankUserService.class);

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return bankingAppRepository.loadUserByUsername(username);
    }

    public BankingAppResponse createUserAccount(CreateBankUserRequest createBankUserRequest) throws AccountNameAlreadyExistsException, InvalidAmountException {
        checkAccountName(createBankUserRequest.getAccountName());
        validateDeposit(createBankUserRequest.getInitialDeposit());

        BankUser newUser = BankUser.builder()
                .accountName(createBankUserRequest.getAccountName())
                .password(passwordEncoder.encode(createBankUserRequest.getAccountPassword()))
                .accountNumber(generateAccountNumber())
                .balance(createBankUserRequest.getInitialDeposit())
                .build();
        bankingAppRepository.save(newUser);

        logger.info("createUserAccount - Success {} {}", newUser, bankingAppRepository.findAll());

        return BankingAppResponse.builder()
                .responseCode(HttpStatus.CREATED.value())
                .success(true)
                .message("Account successfully created. Your Account Number is: " + newUser.getAccountNumber())
                .build();
    }

    private void checkAccountName(String accountName) throws AccountNameAlreadyExistsException {
        if(!bankingAppRepository.findAll().isEmpty() && bankingAppRepository.findByAccountName(accountName) != null){
            throw new AccountNameAlreadyExistsException("Account name already exists");
        }
    }

    private void validateDeposit(double deposit) throws InvalidAmountException {
        if(deposit < 500){
            throw new InvalidAmountException("Deposit should be 500 and above");
        }
    }

    private String generateAccountNumber() {
        SecureRandom sr = new SecureRandom();
        long accountNumber;
        do {
            accountNumber = Math.abs(sr.nextLong()) % 10_000_000_000L;
        } while (accountNumber < 1_000_000_000L);
        return String.valueOf(accountNumber);
    }

    public LoginResponse authenticate(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getAccountNumber(), loginRequest.getAccountPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        assert userDetails != null;
        String jwtToken = jwtUtils.generateTokenFromUsername(userDetails);
        return LoginResponse.builder()
                .success(true)
                .accessToken(jwtToken)
                .build();
    }
}
