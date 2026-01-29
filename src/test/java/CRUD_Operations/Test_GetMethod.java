package CRUD_Operations;

import org.testng.Assert;
import org.testng.annotations.Test;

//import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class Test_GetMethod {
	
	@Test
	public void test01() {
		//Response response= RestAssured.get("https://jsonplaceholder.typicode.com/users?id=2"); 
		Response response= get("https://jsonplaceholder.typicode.com/users?id=2");
		System.out.println("Response Code :" + response.getStatusCode());
		System.out.println("Response Body :" + response.getBody().asString());
		System.out.println("Respose Time :" + response.getTime());
		System.out.println("Response Header :" + response.getHeader("Content-Type"));
		System.out.println("Response Status line :" + response.getStatusLine());
		
		//validate status code
		int ExpectedStatusCode= 200;
		int ActualStatusCode=response.getStatusCode();
		Assert.assertEquals(ActualStatusCode, ExpectedStatusCode);
	}
	
	//By using BDD format
	@Test
	public void test02() {
		//given,when,then
		System.out.println("TEST02");
		baseURI="https://jsonplaceholder.typicode.com/users";
		given()
		.queryParam("id", "2")
		.when().get()
		.then().statusCode(200).log().all();
		
	}
	

}
