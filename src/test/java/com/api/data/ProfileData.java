package com.api.data;

import com.api.config.ConfigReader;
import com.api.models.request.ProfileRequest;
import net.datafaker.Faker;

public class ProfileData {

    private static final Faker faker = new Faker();

    public static ProfileRequest getProfileData() {

        return new ProfileRequest.Builder()
                .lastName(faker.name().lastName())
                .firstName(faker.name().firstName())
                .email(ConfigReader.getEmail())
                .mobileNumber("07" + faker.number().digits(8))
                .Build();
    }
}