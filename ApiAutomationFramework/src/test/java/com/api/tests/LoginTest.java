package com.api.tests;

import java.util.*;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {
    @Test(description = "verify if api is working", enabled = true, priority = 0, groups = "smoke")
    public void loginApiTest() {
        LoginRequest loginRequest = new LoginRequest("emilys", "emilyspass");
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);

        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println(response.asPrettyString());
        System.out.println("\n Deserialized value \n" + loginResponse.getAccessToken());
        System.out.println(loginResponse.getUsername());
        System.out.println(loginResponse.getEmail());
        Assert.assertTrue(loginResponse.getAccessToken()!=null);
        Assert.assertEquals(loginResponse.getUsername(),"emilys");
        Assert.assertEquals(loginResponse.getEmail(), "emily.johnson@x.dummyjson.com");
        Assert.assertEquals(loginResponse.getImage(),"https://dummyjson.com/icon/emilys/128");

    }
}
//public class LoginTest {
// // instead of passing payload as hard coded we need to create pojo
//    @Test(description = "verify if api is working", enabled = true, priority = 0,groups = "smoke")
//    public void loginApiTest() {
//        AuthService authService = new AuthService();
//        Response response= authService.login("{\"username\": \"emilys\",\"password\":\"emilyspass\" }");
//        System.out.println(response.asPrettyString());
//    }
//}
