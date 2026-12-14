package com.api.test.transactionController;

import com.api.base.AuthService;
import com.api.base.TransactionControllerService;
import com.api.config.ConfigReader;
import com.api.data.TransactionData;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransactionHistoryTest {
    @Test(description = "Verify Transaction history")
    public void getTransactionHistory(){
        LoginRequest loginRequest = new LoginRequest(ConfigReader.getUsername(),ConfigReader.getPassword());
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        Assert.assertEquals(response.statusCode(),200);
        LoginResponse loginResponse = response.as(LoginResponse.class);

        String token = loginResponse.getToken();
        TransactionControllerService transactionControllerService = new TransactionControllerService();
        response = transactionControllerService
                .getTransactionDetails(token,TransactionData.ACCOUNT_NUMBER,TransactionData.PAGE,TransactionData.SIZE);
        Assert.assertEquals(response.statusCode(),200);

    }
}
