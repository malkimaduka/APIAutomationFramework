package com.api.test;

import static io.restassured.RestAssured.*;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.api.listeners.TestListeners.class)
public class LoginAPITest {
    @Test(description = "Verify if LoginAPI is working")
    public void loginTest(){
        LoginRequest loginRequest = new LoginRequest("Malki1234", "Malki1234");
        AuthService authservice = new AuthService();
        Response response = authservice.login(loginRequest);
        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println(response.asPrettyString());
        System.out.println(loginResponse.getToken());

        Assert.assertTrue(loginResponse.getToken() != null);
        Assert.assertEquals(loginResponse.getEmail(),"malkisemi1993315@gmail.com" );
    }
}
