package com.qa.java.test.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.java.api.client.ApiClient;
import com.qa.java.api.endpoints.EndPoints;
import com.qa.java.api.payload.UserPayload;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class CreateUserTest {
	
	@Test
    public void createUser() {

        RestAssured.baseURI = EndPoints.BASE_URL;

        ApiClient api = new ApiClient();

        UserPayload body = new UserPayload("Ravi", "Automation Tester");

        Response response = api.post(EndPoints.USERS, body);

        response.prettyPrint();

        Assert.assertEquals(response.getStatusCode(), 201);
    }

}
