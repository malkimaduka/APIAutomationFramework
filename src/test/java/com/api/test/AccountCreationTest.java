package com.api.test;

import com.api.base.AuthService;
import com.api.data.CustomerData;
import com.api.models.request.SignUpRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountCreationTest {

    @Test(description = "Verify account creation")
    public void createAccountTest() {

        SignUpRequest signUpRequest =
                CustomerData.getCustomerData();

        AuthService authService = new AuthService();

        Response response =
                authService.signup(signUpRequest);

        Assert.assertEquals(
                response.asPrettyString(),
                "User registered successfully!"
        );
    }
}
