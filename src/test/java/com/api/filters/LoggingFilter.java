
package com.api.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggingFilter implements Filter {

    private static final Logger logger =
            LogManager.getLogger(LoggingFilter.class);

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext ctx) {

        logRequest(requestSpec);

        Response response = ctx.next(requestSpec, responseSpec);

        logResponse(response);

        return response;
    }

    public void logRequest(
            FilterableRequestSpecification requestSpec) {

        logger.info("BASE URI: {}", requestSpec.getBaseUri());

        logger.info("Request Header: {}",
                maskHeaders(requestSpec.getHeaders().toString()));

        Object body = requestSpec.getBody();

        if (body != null) {
            logger.info("Request Payload: {}",
                    maskSensitiveData(body.toString()));
        }
    }

    public void logResponse(Response response) {

        logger.info("Status Code: {}", response.getStatusCode());

        logger.info("Response Header: {}",
                maskHeaders(response.headers().toString()));

        logger.info("Response Body: {}",
                maskSensitiveData(
                        response.getBody().asPrettyString()
                ));
    }

    private String maskSensitiveData(String body) {

        if (body == null) {
            return null;
        }

        return body.replaceAll(
                "(?i)(\"(?:password|token|accessToken|refreshToken|access_token|refresh_token|apiKey)\"\\s*:\\s*\")(?:\\\\.|[^\"\\\\])*(\")",
                "$1********$2"
        );
    }

    private String maskHeaders(String headers) {

        if (headers == null) {
            return null;
        }

        return headers.replaceAll(
                "(?im)^\\s*(Authorization|Proxy-Authorization|Cookie|Set-Cookie|X-API-Key)\\s*[:=].*$",
                "$1: ********"
        );
    }
}
