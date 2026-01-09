package com.hackathon.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class NegativeAPITests {

    @Test
    public void loginWithInvalidCredentials_shouldFail() {
        RestAssured.baseURI = "http://localhost:8080/api";

        String requestBody = """
            {
              "email": "wrong@example.com",
              "password": "wrongpass"
            }
        """;

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/auth/login")
                .then()
                .extract().response();

        int statusCode = response.getStatusCode();
        String message = response.getBody().asString();

        System.out.println("Invalid Login Response: " + message);

        Assert.assertTrue(statusCode == 400 || statusCode == 401, "Expected 400 or 401 for invalid login");
    }

    @Test
    public void accessProtectedAPIWithoutToken_shouldFail() {
        RestAssured.baseURI = "http://localhost:8080/api";

        Response response = given()
                .when()
                .get("/workflows")
                .then()
                .extract().response();

        int statusCode = response.getStatusCode();
        String message = response.getBody().asString();

        System.out.println("Unauthorized Access Response: " + message);

        Assert.assertEquals(statusCode, 401, "Expected 401 Unauthorized when no token is provided");
    }
}
