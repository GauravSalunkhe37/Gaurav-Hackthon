package com.hackathon.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class TokenManager {

    private static String token;

    public static String getToken(String email, String password) {
        if (token == null) {
            token = generateToken(email, password);
        }
        return token;
    }

    private static String generateToken(String email, String password) {
        RestAssured.baseURI = "http://localhost:8080/api";

        String requestBody = String.format("""
            {
              "email": "%s",
              "password": "%s"
            }
        """, email, password);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract().response();

        // Try to extract token from response
        String tokenValue = response.jsonPath().getString("token");
        if (tokenValue == null) {
            tokenValue = response.jsonPath().getString("accessToken"); // fallback
        }

        return tokenValue;
    }
}
