package com.api.test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.config.ConfigReader;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetProfileRequestTest {
    @Test(description = "Verify get profile details" )
    public void getProfileInfoTest(){
        LoginRequest loginRequest = new LoginRequest(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );
        AuthService authservice = new AuthService();
        Response response = authservice.login(loginRequest);
        Assert.assertEquals(response.statusCode(), 200);

        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println(loginResponse.getToken());

        UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
        response = userProfileManagementService.getProfile(loginResponse.getToken());
        UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
        System.out.println(userProfileResponse.getUsername());

    }
}