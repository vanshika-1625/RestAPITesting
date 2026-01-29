package CRUD_Operations;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Test_PostMethod {
	
	@Test
	public void test03() {
		//Specify base URI 
		RestAssured.baseURI="https://jsonplaceholder.typicode.com/users";
		//Request object(whenever you want to send request to the server)
		RequestSpecification httpRequest=RestAssured.given();
		
		//Request payload sending along with post request
		JSONObject jsonobj= new JSONObject();
		jsonobj.put("name", "Robert");
		jsonobj.put("username","Rob");
		
		httpRequest.header("Content-Type","application/json");
		httpRequest.body(jsonobj.toJSONString());
		
		Response response=httpRequest.request(Method.POST);
		
		//print response in console window
		String responseBody=response.getBody().asString();
		System.out.println("Response Body is:"+responseBody);
		
		//status code validation
		 int statusCode=response.getStatusCode();
		 System.out.println("Status code is: "+statusCode);
		 Assert.assertEquals(statusCode, 201);    
	}
	
	@Test
	public void test04() {
		
		// by using BDD format
		
	JSONObject jsonData= new JSONObject();
	jsonData.put("name","Mathew");
	jsonData.put("username","matt");
	
	RestAssured.baseURI="https://jsonplaceholder.typicode.com/users";
	RestAssured.given()
	.header("Content-Type","application/json")
	.contentType(ContentType.JSON)
	.body(jsonData.toJSONString())
	.when().post()
	.then().statusCode(201).log().all();
	
 }
}
