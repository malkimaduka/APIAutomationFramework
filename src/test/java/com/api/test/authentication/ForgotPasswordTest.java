package com.api.test.authentication;

import com.api.base.AuthService;
import com.api.data.ProfileData;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ForgotPasswordTest {
    @Test(description = "Verify forgot password")
    public void forgotPasswordTest() {
        AuthService authService = new AuthService();
        Response response = authService.forgotPassword(ProfileData.FORGOT_PASSWORD_EMAIL);
        Assert.assertEquals(response.statusCode(),200);
        Assert.assertEquals(response.jsonPath().getString("message"),ProfileData.FORGOT_PASSWORD_MESSAGE);
    }
}
