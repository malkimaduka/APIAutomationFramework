package com.api.test.authentication.accountCreation;

import com.api.base.AuthService;
import com.api.data.ProfileData;
import com.api.data.UserCreationData;
import com.api.models.request.SignUpRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.api.listeners.TestListeners.class)
public class AccountCreationTest {

    @Test(description = "User Registration Scenario 1: Successful User Registration - A new user with valid details should successfully register.")
    public void createAccountTest() {

        SignUpRequest signUpRequest = UserCreationData.getCustomerData();
        AuthService authService = new AuthService();
        Response response = authService.signup(signUpRequest);
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.asPrettyString(), ProfileData.USER_CREATION_SUCCESS_MESSAGE);
    }
}
