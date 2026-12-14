package com.api.test.transactionController;

import com.api.base.AccountControllerService;
import com.api.base.AuthService;
import com.api.base.TransactionControllerService;
import com.api.config.ConfigReader;
import com.api.data.TransactionData;
import com.api.models.request.LoginRequest;
import com.api.models.request.DepositAndWithdrawRequest;
import com.api.models.response.AccountResponse;
import com.api.models.response.LoginResponse;
import com.api.models.response.TransactionResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DepositAmountTest {

    @Test(description = "Verify money deposit")
    public void moneyDepositToAccount() {

        // Login
        LoginRequest loginRequest = new LoginRequest(ConfigReader.getUsername(), ConfigReader.getPassword());
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        Assert.assertEquals(response.statusCode(), 200);

        LoginResponse loginResponse = response.as(LoginResponse.class);
        String token = loginResponse.getToken();

        // GET account details
        AccountControllerService accountControllerService = new AccountControllerService();

        response = accountControllerService.getAccount(token, TransactionData.ACCOUNT_NUMBER);
        Assert.assertEquals(response.statusCode(), 200);
        AccountResponse accountResponse = response.as(AccountResponse.class);

        int initialBalance = accountResponse.getBalance();

        // Deposit money
        DepositAndWithdrawRequest depositAndWithdrawRequest = TransactionData.getDepositData();

        TransactionControllerService transactionControllerService = new TransactionControllerService();
        response = transactionControllerService.depositMoney(token, depositAndWithdrawRequest);
        Assert.assertEquals(response.statusCode(), 200);
        TransactionResponse transactionResponse = response.as(TransactionResponse.class);

        int expectedBalance = initialBalance + TransactionData.DEPOSIT_AMOUNT;

        // Verify transaction response
        Assert.assertNotNull(transactionResponse.getId(),"Account id is missing");
        Assert.assertNotNull(transactionResponse.getTransactionReference());
        Assert.assertEquals(transactionResponse.getSourceAccount(), TransactionData.ACCOUNT_NUMBER);
        Assert.assertEquals(transactionResponse.getAmount(), TransactionData.DEPOSIT_AMOUNT);
        Assert.assertEquals(transactionResponse.getBalanceAfterTransaction(), expectedBalance);
        Assert.assertEquals(transactionResponse.getType(), TransactionData.TRANSACTION_TYPE);
        Assert.assertEquals(transactionResponse.getStatus(), TransactionData.EXPECTED_STATUS);
        Assert.assertEquals(transactionResponse.getDescription(), TransactionData.DESCRIPTION);
    }
}