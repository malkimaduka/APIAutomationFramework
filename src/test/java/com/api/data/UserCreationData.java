package com.api.data;

import com.api.config.ConfigReader;
import net.datafaker.Faker;
import com.api.models.request.SignUpRequest;
import java.util.UUID;

public class UserCreationData {

    private static final Faker faker = new Faker();

    public static SignUpRequest getCustomerData() {

        String uniqueId = UUID.randomUUID()
                .toString().substring(0, 12);

        return new SignUpRequest.Builder()
                .username("user" + uniqueId)
                .email("user" + uniqueId + "@example.com")
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .password(faker.internet().password(
                        10, 15, true, true, true))
                .mobileNumber("07" + faker.number().digits(8))
                .Build();
    }
    public static SignUpRequest getExistingCustomerData() {

        String uniqueId = UUID.randomUUID()
                .toString().substring(0, 12);

        return new SignUpRequest.Builder()
                .username(ConfigReader.getUsername())
                .email("user" + uniqueId + "@example.com")
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .password(ConfigReader.getPassword())
                .mobileNumber("07" + faker.number().digits(8))
                .Build();
    }
    public static SignUpRequest getCustomerDataWithIncorrectPasswordFormat() {

        String uniqueId = UUID.randomUUID()
                .toString().substring(0, 12);

        return new SignUpRequest.Builder()
                .username("user" + uniqueId)
                .email("user" + uniqueId + "@example.com")
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .password("12")
                .mobileNumber("07" + faker.number().digits(8))
                .Build();
    }
}