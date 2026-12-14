package com.api.test.authentication.accountCreation;

import com.api.base.AuthService;
import com.api.data.ProfileData;
import com.api.data.UserCreationData;
import com.api.models.request.SignUpRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountCreationWithInvalidPasswordFormatTest {
    @Test(description = "User Registration Scenario 3: Registration with Invalid Password Format - Each case should return appropriate validation error.")
    public void createAccountWithInvalidPasswordFormat(){
        SignUpRequest signUpRequest = UserCreationData.getCustomerDataWithIncorrectPasswordFormat();
        AuthService authService = new AuthService();
        Response response = authService.signup(signUpRequest);
        Assert.assertEquals(response.statusCode(),500);
        Assert.assertEquals(response.jsonPath().getString("error"), ProfileData.USER_REGISTRATION_ERROR);
        Assert.assertEquals(response.jsonPath().getString("message"), ProfileData.USER_REGISTRATION_MESSAGE);
    }
}
