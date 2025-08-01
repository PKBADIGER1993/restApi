package com.bookStore;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseApiTest {
    protected RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .baseUri(PropertyUtil.getProperty("base.url"))
                .contentType("application/json");
    }
}