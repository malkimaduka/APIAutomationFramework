package com.api.data;

import com.api.config.ConfigReader;
import com.api.models.request.ProfileRequest;
import net.datafaker.Faker;

public class ProfileData {
    public static final String USER_NAME = "Malki1234";
    public static final String EMAIL = "malkisemi1993315@gmail.com";
    public static final String FORGOT_PASSWORD_EMAIL = "malkisemi19933@gmail.com";
    public static final String FORGOT_PASSWORD_MESSAGE =
            "If your email exists in our system, you will receive reset instructions.";
    public static final String INVALID_LOGIN_ERROR = "Invalid Credentials";
    public static final String INVALID_LOGIN_MESSAGE = "The username or password you entered is incorrect";
    public static final String USER_REGISTRATION_ERROR = "System Error";
    public static final String USER_REGISTRATION_MESSAGE = "An unexpected error occurred";
    public static final String USER_REGISTRATION_WITH_EXISTING_USEr_MESSAGE ="Error: Username is already taken!";
    public static final String USER_CREATION_SUCCESS_MESSAGE ="User registered successfully!";


    private static final Faker faker = new Faker();

    public static ProfileRequest getProfileData() {

        return new ProfileRequest.Builder()
                .lastName(faker.name().lastName())
                .firstName(faker.name().firstName())
                .email(EMAIL)
                .mobileNumber("07" + faker.number().digits(8))
                .Build();
    }
}