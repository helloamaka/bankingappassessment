package com.web.bankingapp.data.user.login;

import lombok.Data;

@Data
public class LoginRequest {
    private String accountNumber;
    private String accountPassword;
}
