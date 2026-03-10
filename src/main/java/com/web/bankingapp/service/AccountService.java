package com.web.bankingapp.service;

import com.web.bankingapp.data.account.Account;
import com.web.bankingapp.data.account.AccountInfoResponse;
import com.web.bankingapp.data.generic.BankingAppResponse;
import com.web.bankingapp.data.statement.AccountStatement;
import com.web.bankingapp.data.user.create.BankUser;
import com.web.bankingapp.repository.TransactionRepository;
import com.web.bankingapp.util.AccountUtil;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountUtil accountUtil;

    public AccountInfoResponse fetchAccountInfo(String accountNumber) throws BadRequestException {
        BankUser bankUser = accountUtil.validateAccountExists(accountNumber);
        Account account = new Account();
        account.setAccountNumber(bankUser.getAccountNumber());
        account.setBalance(bankUser.getBalance());
        account.setAccountName(bankUser.getAccountName());

        BankingAppResponse bankingAppResponse = BankingAppResponse.builder()
                .responseCode(HttpStatus.OK.value())
                .success(true)
                .message("Success")
                .build();

        return AccountInfoResponse.builder()
                .bankingAppResponse(bankingAppResponse)
                .account(account)
                .build();
    }


    public List<AccountStatement> fetchAccountStatement(String accountNumber) throws BadRequestException {
        accountUtil.validateAccountExists(accountNumber);
        return transactionRepository.fetchStatementByAccountNumber(accountNumber);
    }
}
