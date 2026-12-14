package com.api.test.accountManagement;

import com.api.base.AccountControllerService;
import com.api.base.AuthService;
import com.api.config.ConfigReader;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RetrieveAllUserAccountsTest {
    @Test(description = " Get All User Accounts - List all accounts associated with a user.")
    public void getAllUserAccounts(){
        LoginRequest loginRequest = new LoginRequest(ConfigReader.getUsername(),ConfigReader.getPassword());
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        Assert.assertEquals(response.statusCode(),200);
        LoginResponse loginResponse = response.as(LoginResponse.class);

        String token = loginResponse.getToken();

        AccountControllerService accountControllerService = new AccountControllerService();
        response = accountControllerService.getAllAccounts(token);
        Assert.assertEquals(response.getStatusCode(),200);
    }
}
