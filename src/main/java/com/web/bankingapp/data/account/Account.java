package com.web.bankingapp.data.account;

import lombok.Data;

@Data
public class Account {
    private String accountName;
    private String accountNumber;
    private Double balance;
}
