package com.api.base;


import com.api.models.request.LoginRequest;
import io.restassured.response.Response;

public class AuthService extends BaseService {
    private static final String BASE_PATH = "/user/login";
    public Response login(LoginRequest paylod){
        return postRequest(paylod,BASE_PATH);
    }
}
