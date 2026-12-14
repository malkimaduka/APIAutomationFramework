package com.api.test.authentication.accountCreation;

import com.api.base.AuthService;
import com.api.data.ProfileData;
import com.api.data.UserCreationData;
import com.api.models.request.SignUpRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountCreationWithExistingUserNameTest {
    @Test(description = "User Registration Scenario 2: Registration with Existing Username - Registration should fail if username already exists")
    public void createAccountWithExistingUserName(){
        SignUpRequest signUpRequest = UserCreationData.getExistingCustomerData();
        AuthService authService = new AuthService();
        Response response = authService.signup(signUpRequest);
        Assert.assertEquals(response.statusCode(),400);
        Assert.assertEquals(response.asPrettyString(), ProfileData.USER_REGISTRATION_WITH_EXISTING_USEr_MESSAGE);

    }

}
