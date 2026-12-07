package com.api.test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountCreationTest {
    @Test(description = "Verify account creation")
    public void createAccountTest(){
        SignUpRequest signUpRequest  =  new SignUpRequest.Builder()
                .username("Malki123")
                .email("malkisemi19933@gmail.com")
                .firstName("Malkimn")
                .lastName("Semininm")
                .password("Malki123")
                .mobileNumber("0710576463")
                .Build();

        AuthService authService= new AuthService();
        Response response = authService.signup(signUpRequest);
        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.asPrettyString(), "User registered successfully!");
    }
}
