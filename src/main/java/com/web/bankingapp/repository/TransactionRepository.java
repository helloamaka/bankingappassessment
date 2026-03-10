package com.web.bankingapp.repository;

import com.web.bankingapp.data.statement.AccountStatement;
import com.web.bankingapp.data.user.create.BankUser;
import com.web.bankingapp.service.BankUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class TransactionRepository {
    private final Map<String, List<AccountStatement>> transactionHistory = new HashMap<>();
    private Logger logger = LoggerFactory.getLogger(TransactionRepository.class);

    public void save(String accountNumber, AccountStatement accountStatement) {
        for(Map.Entry<String, List<AccountStatement>> entry : transactionHistory.entrySet()){
            Optional<AccountStatement> userStatement = entry.getValue().stream().filter(bankUser -> bankUser.getAccountNumber().equals(accountNumber)).findFirst();
            if(userStatement.isPresent()){
                List<AccountStatement> allBankStatements = transactionHistory.getOrDefault(accountNumber, new ArrayList<>());
                allBankStatements.add(accountStatement);
                transactionHistory.put(accountNumber, allBankStatements);

                logger.info("stat: {}", transactionHistory.get(accountNumber));
            }
        }
    }

    public List<AccountStatement> fetchStatementByAccountNumber(String accountNumber) {
        for(Map.Entry<String, List<AccountStatement>> entry : transactionHistory.entrySet()){
            Optional<AccountStatement> userStatement = entry.getValue().stream().filter(bankUser -> bankUser.getAccountNumber().equals(accountNumber)).findFirst();
            if(userStatement.isPresent()){;
                return transactionHistory.get(accountNumber);
            }
        }
        return null;
    }
}
