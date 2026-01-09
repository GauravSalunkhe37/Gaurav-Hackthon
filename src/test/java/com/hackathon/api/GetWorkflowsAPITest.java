package com.hackathon.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetWorkflowsAPITest {

    @Test
    public void getAllWorkflows_shouldReturn200AndList() {
        RestAssured.baseURI = "http://localhost:8080/api";

        String token = TokenManager.getToken("admin@example.com", "admin123");

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/workflows")
                .then()
                .extract().response();

        int statusCode = response.getStatusCode();
        String responseBody = response.getBody().asString();

        System.out.println("Response: " + responseBody);

        Assert.assertEquals(statusCode, 200, "Expected status code 200 OK");
        Assert.assertTrue(responseBody.contains("title") || responseBody.contains("id"),
                "Response should contain workflow data");
    }
}
