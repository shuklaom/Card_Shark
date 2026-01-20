package test.java.com.cardshark.controller;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.assertEquals;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class UserControllerTest
{
	private String tempUsername = "";
	private String tempEmail = "";

	@BeforeAll
	public void setup()
	{
		baseURI = "http://coms-309-009.class.las.iastate.edu";
		RestAssured.port = 8080;
		Random rand = new Random();
		for (int i = 0; i < 10; i++)
		{
			tempUsername += (char) ('a' + rand.nextInt(26)) + "";
			tempEmail += (char) ('a' + rand.nextInt(26)) + "";
		}
	}
	
//	@Test
//	public void responseTimeOfUser() 
//	{
//		 Response response = RestAssured.get("/user/all");
//		    long timeInMS = response.time();
//		    long timeInS = response.timeIn(TimeUnit.SECONDS);
//		    
//		    assertEquals(timeInS, timeInMS/1000);
//	}



	


	
}