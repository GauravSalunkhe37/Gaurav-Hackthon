package com.hackathon.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoginAPITest {

    @Test
    public void loginAsAdmin_shouldReturn200AndToken() {
        RestAssured.baseURI = "http://localhost:8080/api";

        String requestBody = """
            {
              "email": "admin@example.com",
              "password": "admin123"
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
        String responseBody = response.getBody().asString();

        System.out.println("Response: " + responseBody);

        Assert.assertEquals(statusCode, 200, "Expected status code 200");
        Assert.assertTrue(responseBody.contains("token") || responseBody.contains("accessToken"),
                "Response should contain a token");
    }
}
