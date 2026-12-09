package com.api.data;

import net.datafaker.Faker;
import com.api.models.request.SignUpRequest;
import java.util.UUID;

public class CustomerData {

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
}