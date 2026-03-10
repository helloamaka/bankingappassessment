package com.web.bankingapp.util;

import com.web.bankingapp.data.user.create.BankUser;
import com.web.bankingapp.repository.BankingAppRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AccountUtil {
    @Autowired
    private BankingAppRepository bankingAppRepository;

    public BankUser validateAccountExists(String accountNumber) throws BadRequestException {
        BankUser bankUser = bankingAppRepository.findByAccountNumber(accountNumber);
        if(bankUser == null){
            throw new BadRequestException("Account does not exist");
        }
        return bankUser;
    }
}
