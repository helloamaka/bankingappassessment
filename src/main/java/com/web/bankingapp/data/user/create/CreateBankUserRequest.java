package com.web.bankingapp.data.user.create;

import lombok.Data;

@Data
public class CreateBankUserRequest {
    private String accountName;
    private String accountPassword;
    private double initialDeposit;
}
