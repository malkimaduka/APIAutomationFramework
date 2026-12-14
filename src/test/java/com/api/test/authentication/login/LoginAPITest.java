package com.api.test.authentication.login;

import com.api.base.AuthService;
import com.api.data.ProfileData;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.api.config.ConfigReader;

@Listeners(com.api.listeners.TestListeners.class)
public class LoginAPITest {
    @Test(description = "Login Scenario 1: Successful Login - User logs in with correct username and password.")
    public void loginTest() {
        LoginRequest loginRequest = new LoginRequest(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );
        AuthService authservice = new AuthService();
        Response response = authservice.login(loginRequest);
        Assert.assertEquals(response.statusCode(), 200);
        LoginResponse loginResponse = response.as(LoginResponse.class);
        Assert.assertNotNull(loginResponse.getToken());
        Assert.assertEquals(loginResponse.getEmail(), ProfileData.EMAIL);
        Assert.assertEquals(loginResponse.getUsername(),ProfileData.USER_NAME);
    }
}
