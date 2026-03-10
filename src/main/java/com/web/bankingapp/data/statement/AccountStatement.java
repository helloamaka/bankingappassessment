package com.web.bankingapp.data.statement;

import com.web.bankingapp.data.enums.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
public class AccountStatement {
    private Date transactionDate;
    private TransactionType transactionType;
    private String narration;
    private Double amount;
    private Double accountBalance;
    private String accountNumber;
}
