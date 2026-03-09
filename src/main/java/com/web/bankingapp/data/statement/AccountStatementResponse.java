package com.web.bankingapp.data.statement;

import com.web.bankingapp.data.enums.TransactionType;
import lombok.Data;

import java.util.Date;

@Data
public class AccountStatementResponse {
    private Date transactionDate;
    private TransactionType transactionType;
    private String narration;
    private Double amount;
    private Double accountBalance;
}
