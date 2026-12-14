package com.api.test.authentication.login;

import com.api.base.AuthService;
import com.api.data.LoginData;
import com.api.data.ProfileData;
import com.api.models.request.LoginRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest {
    @Test(description = "Login Scenario 2: Login with Invalid Credentials - Each case should return appropriate error message")
    public void loginWithInvalidCredentials(){
        LoginRequest loginRequest = LoginData.getInvalidCredentials();

        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        Assert.assertEquals(response.statusCode(),401);
        Assert.assertEquals(response.jsonPath().getString("error"), ProfileData.INVALID_LOGIN_ERROR);
        Assert.assertEquals(response.jsonPath().getString("message"),ProfileData.INVALID_LOGIN_MESSAGE);
    }
}
