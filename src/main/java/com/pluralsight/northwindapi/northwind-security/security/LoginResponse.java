package com.pluralsight.northwindapi.northwind;

// the JSON answer to a good login: { "token": "eyJ..." }
public class LoginResponse {

    private String token;

    public LoginResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
