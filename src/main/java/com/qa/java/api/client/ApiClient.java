package com.qa.java.api.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiClient {
	public Response get(String endpoint) {

        return RestAssured
                .given()
                .header("x-api-key","free_user_3GkgxpVhGyJf9SIMuQddA54lkV8")
                .when()
                .get(endpoint);
    }
	
	public Response post(String endpoint, Object body) {

        return RestAssured
                .given()
                .contentType("application/json")
                .body(body)
                .when()
                .post(endpoint);
    }
	
	public Response put(String endpoint, Object body) {

        return RestAssured
                .given()
                .contentType("application/json")
                .body(body)
                .when()
                .put(endpoint);
    }
	
	 public Response delete(String endpoint) {

	        return RestAssured
	                .given()
	                .when()
	                .delete(endpoint);
	    }
	
	



}
