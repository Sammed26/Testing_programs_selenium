package com.api;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.authentication.OAuthSignature;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class RestMethods {

	
	public void deleteData()
	{
		RequestSpecification req = RestAssured.given();
		Response res = req.delete("http://localhost:9090/deleteData/1");
		
		int status_code_received = res.statusCode();
		System.out.println("status code received = " + status_code_received);
		
		String bodydata = res.getBody().asString();
		System.out.println(bodydata);
		
		Assert.assertEquals(200, status_code_received);
	}
	
	
	public void basicAuth()
	{
		Response res = RestAssured.given().auth().basic("user", "passwod")
			.when().get("https://httpbin.org/basic-auth/user/passwd");
		
		int status_code_received = res.statusCode();
		System.out.println("status code received = " + status_code_received);
		
		String bodydata = res.getBody().asString();
		System.out.println(bodydata);
		
		Assert.assertEquals(200, status_code_received);
	}
	
	
	@Test
	public void digestAuth()
	{
		Response res = RestAssured.given().auth().digest("user", "pass").when()
		.get("https://httpbin.org/digest-auth/auth/user/pass");
		
		int status_code_received = res.statusCode();
		System.out.println("status code received = " + status_code_received);
		
		String bodydata = res.getBody().asString();
		System.out.println(bodydata);
		
		Assert.assertEquals(200, status_code_received);
	}
	
	@Test
	public void oAuth10()
	{
		OAuthSignature mysig = new OAuthSignature("HMAC-SHA1");
		
		Response res = RestAssured.given().auth().oauth("RKCGzna7bv9YD57c", "D+EdQ-gs$-%@2Nu7", "", "", "HMAC-SHA1").get("https://postman-echo.com/oauth1");
	
		int status_code_received = res.statusCode();
		System.out.println("status code received = " + status_code_received);
		
		String bodydata = res.getBody().asString();
		System.out.println(bodydata);
		
		Assert.assertEquals(200, status_code_received);
	
	}
	
}
