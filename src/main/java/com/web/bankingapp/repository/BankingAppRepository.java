package com.web.bankingapp.repository;

import com.web.bankingapp.data.user.create.BankUser;
import com.web.bankingapp.service.TransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class BankingAppRepository {

    @Autowired
    private InMemoryUserDetailsManager inMemoryUserDetailsManager;
    private final Map<Object, List<BankUser>> bankUsers = new HashMap<>();
    private Logger logger = LoggerFactory.getLogger(BankingAppRepository.class);
    public void save(BankUser bankUser) {
        inMemoryUserDetailsManager.createUser(bankUser);
        addUserToStorage(bankUser);
    }

    private void addUserToStorage(BankUser bankUser) {
        List<BankUser> allBankUsers = bankUsers.getOrDefault("bankAccounts", new ArrayList<>());
        allBankUsers.add(bankUser);
        bankUsers.put("bankAccounts", allBankUsers);
    }


    public BankUser findByAccountName(String accountName) {
        for(Map.Entry<Object, List<BankUser>> entry : bankUsers.entrySet()){
            Optional<BankUser> foundBankUser = entry.getValue().stream().filter(bankUser -> bankUser.getAccountName().equals(accountName)).findFirst();
            if(foundBankUser.isPresent()){
                return foundBankUser.get();
            }
        }
        return null;
    }

    public BankUser findByAccountNumber(String accountNumber) {
        for(Map.Entry<Object, List<BankUser>> entry : bankUsers.entrySet()){
            Optional<BankUser> foundBankUser = entry.getValue().stream().filter(bankUser -> bankUser.getAccountNumber().equals(accountNumber)).findFirst();
            if(foundBankUser.isPresent()){
                return foundBankUser.get();
            }
        }
        return null;
    }

    public Map<Object, List<BankUser>> findAll() {
        return bankUsers;
    }

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return inMemoryUserDetailsManager.loadUserByUsername(username);
    }

    public void update(BankUser bankUser) {
        findByAccountNumber(bankUser.getAccountNumber());
    }
}
