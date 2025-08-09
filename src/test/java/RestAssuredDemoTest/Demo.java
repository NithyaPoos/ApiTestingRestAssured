package RestAssuredDemoTest;
import java.util.HashMap;

import org.testng.Assert;

import io.restassured.*;
import io.restassured.http.Header;
import io.restassured.response.Response;

public class Demo {

	public static void main(String[] args) {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";

		//given()----headers(content type,token if required)
		//when()-----body(payload if required,http method -GET/POST/PUT/PATCH/DELETE)
		//then()-----response json

		
		Response resp=

				RestAssured
				.given()
				.header(new Header("content-type","application/json"))
				.when()
				.body("{\"username\":\"mithun@ta.com\",\"password\":\"mithun\"}")
				.post("login");

		//Assert.assertEquals(resp.getStatusCode(),201);
		resp.prettyPrint();
        //print headers  
		System.out.println("Status Code Response Body :: "+resp.getStatusCode());
		resp.getHeaders().forEach(header->{
			System.out.println("Headers name :: value" +header.getName() +" :: "+header.getValue());
			                               });
		
		//print token
		String token=resp.jsonPath().get("[0].token");
		System.out.println("Token :: "+token);
		

		//Map for headers
		HashMap<String,String> headers=new HashMap<>();
		headers.put("content-type","application/json");
		headers.put("Token",token);

//
//		//or
//		Response resp1=
//		RestAssured
//		.given()
//		.header(new Header("content-type","application/json"))
//		.when()
//		.body("{\"username\":\"mithun@ta.com\",\"password\":\"mithun\"}")
//		.post("login")
//		.then()
//		.assertThat().statusCode(201).extract().response();     
//
//		System.out.println("Status Code Response1 Body :: \n"+resp.getBody().asString());
//		
		
		
		//get Request-no payload-data required for get (required -headers(type,token))
		Response getRequestResponse=
		RestAssured
		.given()
		.headers(headers)
//			.header(new Header("content-type","application/json"))
//			.header(new Header("Token",token))
		.when()
			.get("getdata")
		.then()
			.assertThat()
			.statusCode(200)
			.extract().response();
		
		getRequestResponse.prettyPrint();
		
		

	}

}
