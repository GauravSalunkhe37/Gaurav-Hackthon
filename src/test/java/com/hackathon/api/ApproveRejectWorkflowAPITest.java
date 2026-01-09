package com.hackathon.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ApproveRejectWorkflowAPITest {

    @Test
    public void createAndApproveWorkflow_shouldSucceed() {
        RestAssured.baseURI = "http://localhost:8080/api";
        String token = TokenManager.getToken("admin@example.com", "admin123");

        // Step 1: Create a workflow
        String requestBody = """
            {
              "title": "Approval Test Workflow",
              "description": "Workflow to test approval",
              "priority": "High",
              "category": "Finance"
            }
        """;

        Response createResponse = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/workflows")
                .then()
                .statusCode(201)
                .extract().response();

        String workflowId = createResponse.jsonPath().getString("id");
        Assert.assertNotNull(workflowId, "Workflow ID should not be null");

        // Step 2: Approve the workflow
        Response approveResponse = given()
                .header("Authorization", "Bearer " + token)
                .when()
                .put("/workflows/" + workflowId + "/approve")
                .then()
                .extract().response();

        int approveStatus = approveResponse.getStatusCode();
        String approveMessage = approveResponse.getBody().asString();

        System.out.println("Approve Response: " + approveMessage);

        Assert.assertEquals(approveStatus, 200, "Expected status code 200 on approval");
        Assert.assertTrue(approveMessage.toLowerCase().contains("approved"), "Response should confirm approval");
    }
}
