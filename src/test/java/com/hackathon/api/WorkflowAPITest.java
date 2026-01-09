package com.hackathon.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class WorkflowAPITest {

    @Test
    public void createWorkflow_shouldReturn201() {
        RestAssured.baseURI = "http://localhost:8080/api";

        String token = TokenManager.getToken("admin@example.com", "admin123");

        String requestBody = """
            {
              "title": "Hackathon Workflow",
              "description": "This is a test workflow created via API",
              "priority": "High",
              "category": "Finance"
            }
        """;

        Response response = given()
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(requestBody)
                .when()
                .post("/workflows")
                .then()
                .extract().response();

        int statusCode = response.getStatusCode();
        String responseBody = response.getBody().asString();

        System.out.println("Response: " + responseBody);

        Assert.assertEquals(statusCode, 201, "Expected status code 201 Created");
        Assert.assertTrue(responseBody.contains("id") || responseBody.contains("workflowId"),
                "Response should contain workflow ID");
    }
}
