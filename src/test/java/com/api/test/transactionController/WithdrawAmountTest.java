package com.api.test.transactionController;

import com.api.base.AccountControllerService;
import com.api.base.AuthService;
import com.api.base.TransactionControllerService;
import com.api.config.ConfigReader;
import com.api.data.TransactionData;
import com.api.models.request.DepositAndWithdrawRequest;
import com.api.models.request.LoginRequest;
import com.api.models.response.AccountResponse;
import com.api.models.response.LoginResponse;
import com.api.models.response.TransactionResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WithdrawAmountTest {
    @Test(description = "Withdraw Money from the Account")
    public void withDrawMoney(){
        LoginRequest loginRequest = new LoginRequest(ConfigReader.getUsername(), ConfigReader.getPassword());
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);
        Assert.assertEquals(response.statusCode(),200);
        LoginResponse loginResponse = response.as(LoginResponse.class);
        String token = loginResponse.getToken();

        //Verify Account Balance before withdraw money;
        AccountControllerService accountControllerService = new AccountControllerService();
        response = accountControllerService.getAccount(token, TransactionData.TO_ACCOUNT);
        Assert.assertEquals(response.statusCode(),200);
        AccountResponse accountResponse = response.as(AccountResponse.class);
        int AccountBalance = accountResponse.getBalance();

        Assert.assertTrue(AccountBalance >= TransactionData.WITHDRAW_AMOUNT,
                "Available balance is not sufficient");

        //Perform money withdrawal
        DepositAndWithdrawRequest depositAndWithdrawRequest = TransactionData.getWithdrawDetails();
        TransactionControllerService transactionControllerService = new TransactionControllerService();
        response = transactionControllerService.withdrawMoney(token, depositAndWithdrawRequest);
        Assert.assertEquals(response.getStatusCode(),200);
        int BalanceAfterTransaction = AccountBalance - TransactionData.WITHDRAW_AMOUNT;
        TransactionResponse transactionResponse = response.as(TransactionResponse.class);
        Assert.assertTrue(transactionResponse.getId() > 0,
                "Transaction ID should be greater than zero"
        );
        Assert.assertNotNull(transactionResponse.getTransactionReference(),
                "Transaction reference cannot be empty");
        Assert.assertEquals(transactionResponse.getSourceAccount(), TransactionData.TO_ACCOUNT);
        Assert.assertEquals(transactionResponse.getTargetAccount(), null);
        Assert.assertEquals(transactionResponse.getAmount(), TransactionData.WITHDRAW_AMOUNT);
        Assert.assertEquals(transactionResponse.getBalanceAfterTransaction(),BalanceAfterTransaction);
        Assert.assertEquals(transactionResponse.getType(), TransactionData.WITHDRAW_TYPE);
        Assert.assertEquals(transactionResponse.getStatus(), TransactionData.EXPECTED_STATUS);
        Assert.assertEquals(transactionResponse.getDescription(), TransactionData.WITHDRAW_DESCRIPTION);
        Assert.assertNotNull(transactionResponse.getTransactionDate(), "Transaction date should not be null");
    }
}
