package com.web.bankingapp.data.user.login;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private String accessToken;
    private boolean success;
}
