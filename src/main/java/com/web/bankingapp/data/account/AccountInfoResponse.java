package com.web.bankingapp.data.account;

import com.web.bankingapp.data.generic.BankingAppResponse;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountInfoResponse {
    private BankingAppResponse bankingAppResponse;
    private Account account;
}
