package com.api.test.transactionController;

import com.api.base.AccountControllerService;
import com.api.base.AuthService;
import com.api.base.TransactionControllerService;
import com.api.config.ConfigReader;
import com.api.data.TransactionData;
import com.api.models.request.LoginRequest;
import com.api.models.request.TransferRequest;
import com.api.models.response.AccountResponse;
import com.api.models.response.LoginResponse;
import com.api.models.response.TransactionResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransferAmountTest {
    @Test(description = "Verify transfer money")
    public void moneyTransfer(){
        LoginRequest loginRequest = new LoginRequest(ConfigReader.getUsername(),ConfigReader.getPassword());
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        Assert.assertEquals(response.statusCode(),200);
        LoginResponse loginResponse =response.as(LoginResponse.class);
        String token = loginResponse.getToken();

        //Verify Source Account Balance
        AccountControllerService accountControllerService = new AccountControllerService();
        response = accountControllerService.getAccount(token,TransactionData.ACCOUNT_NUMBER);
        Assert.assertEquals(response.statusCode(),200);
        AccountResponse accountResponse = response.as(AccountResponse.class);
        int AccountBalance = accountResponse.getBalance();
        System.out.println("Source Account Balance Before Transaction: " + AccountBalance);

        // Perform Transaction
        Assert.assertTrue(AccountBalance >= TransactionData.TRANSFER_AMOUNT,
                "Insufficient account balance to perform the transfer");
        TransferRequest transferRequest = TransactionData.getTransferDetails();
        TransactionControllerService transactionControllerService = new TransactionControllerService();
        response = transactionControllerService.transferMoney(token, transferRequest);
        Assert.assertEquals(response.statusCode(), 200);
        TransactionResponse transactionResponse = response.as(TransactionResponse.class);
        int BalanceAfterTransaction = AccountBalance - TransactionData.TRANSFER_AMOUNT;

        Assert.assertTrue(transactionResponse.getId() > 0,
                "Transaction ID should be greater than zero");
        Assert.assertNotNull(transactionResponse.getTransactionReference(),
                "Transaction reference cannot be null");
        Assert.assertEquals(transactionResponse.getSourceAccount(),TransactionData.ACCOUNT_NUMBER);
        Assert.assertEquals(transactionResponse.getTargetAccount(),TransactionData.TO_ACCOUNT);
        Assert.assertEquals(transactionResponse.getAmount(), TransactionData.TRANSFER_AMOUNT);
        Assert.assertEquals(transactionResponse.getBalanceAfterTransaction(),BalanceAfterTransaction);
        Assert.assertEquals(transactionResponse.getType(),TransactionData.TRANSFER_TYPE);
        Assert.assertEquals(transactionResponse.getStatus(), TransactionData.EXPECTED_STATUS);
        Assert.assertEquals(transactionResponse.getDescription(),TransactionData.TRANSFER_DESCRIPTION);
        Assert.assertNotNull(transactionResponse.getTransactionDate(),"Transaction Date cannot be null");

    }
}
