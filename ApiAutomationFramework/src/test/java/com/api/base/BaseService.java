package com.api.base;

import static io.restassured.RestAssured.*;

import com.api.models.request.LoginRequest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService { //Wrapper for Rest Assured!!
    // Handling for Base URI
    //Creating the request
    // Handling the Response

    private static final String BASE_URL = "https://dummyjson.com/";
    private RequestSpecification requestSpecification;

    public BaseService() {
        //requestSpecification is instance varialbe and to initialise we need a contructor
        // since it's an interface we cannot create an object of interface
        requestSpecification = given().baseUri(BASE_URL);
    }

    protected Response postRequest(Object payload, String endpoint) {
        return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
    }
}
