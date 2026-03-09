package com.web.bankingapp.data.withdrawal;

import lombok.Data;

@Data
public class WithdrawalRequest {
    private String accountNumber;
    private Double withdrawnAmount;
    private String accountPassword;
}
