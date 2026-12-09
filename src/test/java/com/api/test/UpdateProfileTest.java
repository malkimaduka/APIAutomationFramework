package com.api.test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.config.ConfigReader;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.api.data.ProfileData;

public class UpdateProfileTest {

    @Test(description = "Verify update profile details")
    public void updateProfileTest() {

        // Step 1: Login to the existing account
        LoginRequest loginRequest = new LoginRequest(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );

        AuthService authService = new AuthService();

        Response response = authService.login(loginRequest);

        Assert.assertEquals(response.statusCode(), 200,
                "Login failed");

        LoginResponse loginResponse =
                response.as(LoginResponse.class);

        String token = loginResponse.getToken();

        Assert.assertNotNull(token,
                "Authentication token is missing");

        // Step 2: Retrieve existing profile
        UserProfileManagementService userProfileManagementService =
                new UserProfileManagementService();

        response = userProfileManagementService.getProfile(token);

        Assert.assertEquals(response.statusCode(), 200,
                "Failed to retrieve user profile");

        UserProfileResponse userProfileResponse =
                response.as(UserProfileResponse.class);

        Assert.assertEquals(
                userProfileResponse.getUsername(),
                ConfigReader.getUsername(),
                "Username mismatch"
        );

        // Step 3: Generate dynamic profile data
        ProfileRequest profileRequest =
                ProfileData.getProfileData();

        // Step 4: Update user profile
        response = userProfileManagementService.updateProfile(
                token,
                profileRequest
        );

        Assert.assertEquals(response.statusCode(), 200,
                "Profile update failed");

        // Step 5: Retrieve updated profile
        response = userProfileManagementService.getProfile(token);

        Assert.assertEquals(response.statusCode(), 200,
                "Failed to retrieve updated profile");

        UserProfileResponse updatedProfile =
                response.as(UserProfileResponse.class);

        // Step 6: Verify updated profile details
        Assert.assertEquals(
                updatedProfile.getFirstName(),
                profileRequest.getFirstName(),
                "First name mismatch"
        );

        Assert.assertEquals(
                updatedProfile.getLastName(),
                profileRequest.getLastName(),
                "Last name mismatch"
        );

        Assert.assertEquals(
                updatedProfile.getEmail(),
                profileRequest.getEmail(),
                "Email mismatch"
        );

        Assert.assertEquals(
                updatedProfile.getMobileNumber(),
                profileRequest.getMobileNumber(),
                "Mobile number mismatch"
        );
    }
}