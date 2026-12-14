package com.api.base;

import static io.restassured.RestAssured.*;

import com.api.filters.LoggingFilter;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class BaseService {
    private static final String BASE_URL = "http://64.227.160.186:8080/";

    private String authToken;

    static {
        RestAssured.filters(new LoggingFilter());
    }

    protected void setAuthToken(String token) {
        this.authToken = token;
    }

    private RequestSpecification getRequestSpecification() {
        RequestSpecification specification = given().baseUri(BASE_URL);

        if (authToken != null) {
            specification.header(
                    "Authorization", "Bearer " + authToken
            );
        }

        return specification;
    }
    protected Response postRequest(Object payload, String endpoint){
        return getRequestSpecification()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post(endpoint);
    }
    protected Response getRequest( String endpoint){
        return getRequestSpecification()
                .when()
                .get(endpoint);
      }
    protected Response putRequest(Object payload, String endpoint){
        return getRequestSpecification()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .put(endpoint);
    }
    protected Response getRequest(String endpoint, Map<String,Object> queryParams){
        return getRequestSpecification()
                .queryParams(queryParams)
                .log().uri()
                .when()
                .get(endpoint);
    }
}
