package com.api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginApiTest {
    @Test(description = "verify if api is working", enabled = true, priority = 0,groups = "smoke")
    public void loginApiTest() {
     //   RestAssured.baseURI = "https://dummyjson.com/";
        RequestSpecification req = RestAssured.given();
        req.baseUri("https://dummyjson.com/");
        req.header("Content-Type","application/json");
        req.body("{\"username\": \"emilys\",\"password\":\"emilyspass\" }");
       Response res = req.post("/user/login");
       res.then()
                .statusCode(200)
                .log().all();
        System.out.println(res.getBody().asPrettyString());
        Assert.assertEquals(res.getStatusCode(), 200);
    }
}
