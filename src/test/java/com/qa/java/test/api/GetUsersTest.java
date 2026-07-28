package com.qa.java.test.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.java.api.client.ApiClient;
import com.qa.java.api.endpoints.EndPoints;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetUsersTest {
	@Test
    public void getUsers() {

        RestAssured.baseURI = EndPoints.BASE_URL;

        ApiClient api = new ApiClient();

        Response response = api.get(EndPoints.USERS);

        response.prettyPrint();

        Assert.assertEquals(response.getStatusCode(),200);
    }

}
