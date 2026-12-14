package com.api.test.accountManagement;

import com.api.base.AccountControllerService;
import com.api.base.AuthService;
import com.api.config.ConfigReader;
import com.api.data.AccountData;
import com.api.models.request.AccountRequest;
import com.api.models.request.LoginRequest;
import com.api.models.response.AccountResponse;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateSavingsAccountTest {
    @Test(description = "Scenario 1: Create Savings Account - Ensure account is created successfully.")
    public void createSavingsAccount(){
        LoginRequest loginRequest = new LoginRequest(ConfigReader.getUsername(),ConfigReader.getPassword());
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        Assert.assertEquals(response.statusCode(),200);

        LoginResponse loginResponse = response.as(LoginResponse.class);
        String token = loginResponse.getToken();

        //Account Creation
        AccountRequest accountRequest = AccountData.getAccountDetails();
        AccountControllerService accountControllerService = new AccountControllerService();
        response = accountControllerService.createAccount(token, accountRequest);
        Assert.assertEquals(response.statusCode(),200);
        AccountResponse accountResponse = response.as(AccountResponse.class);
        String accountNumber = accountResponse.getAccountNumber();

        //Validate POST response
        Assert.assertNotNull(accountNumber,"Account number is missing");
        Assert.assertEquals(accountResponse.getAccountType(),accountRequest.getAccountType());
        Assert.assertEquals(accountResponse.getBranch(),accountRequest.getBranch());

        //Retrieve account details
        Response getResponse = accountControllerService.getAccount(token,accountNumber);
        Assert.assertEquals(getResponse.statusCode(),200);

        //Validate GET response
        AccountResponse retrievedAccount = getResponse.as(AccountResponse.class);
        Assert.assertEquals(retrievedAccount.getAccountNumber(),accountNumber);
        Assert.assertEquals(retrievedAccount.getBranch(),AccountData.BRANCH);
        Assert.assertEquals(retrievedAccount.getAccountType(),AccountData.ACCOUNT_TYPE);
    }
}
