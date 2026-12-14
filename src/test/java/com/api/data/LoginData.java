package com.api.data;

import com.api.models.request.LoginRequest;

public class LoginData {
    public static final String USERNAME = "invalidUser";
    public static final String PASSWORD = "invalidPassword";

    public static LoginRequest getInvalidCredentials(){
        return new LoginRequest(USERNAME,PASSWORD);
    }
}
