package com.web.bankingapp.data.account;

import com.web.bankingapp.data.generic.BankingAppResponse;
import lombok.Data;

@Data
public class AccountInfoResponse {
    private BankingAppResponse bankingAppResponse;
    private Account account;
}
