package com.web.bankingapp.data.deposit;

import lombok.Data;

@Data
public class DepositRequest {
    private String accountNumber;
    private Double amount;
}
