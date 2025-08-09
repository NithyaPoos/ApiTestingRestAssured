package RestAssuredDemoTest;
import static org.hamcrest.Matchers.*;
import org.testng.Assert;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import org.testng.annotations.Test;

import com.google.gson.Gson;

import Utils.DataForUtils;
import Utils.RestUtils;
import constants1.FileConstants;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

public class LoginTest extends BaseTest	 
{
	@Test(description="-----------ValidCredentialsLoginTest-------------")
	public void loginIntoApp() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		//String payload="{\"username\":\"may2025.Nithya@tekarch.com\",\"password\":\"Tekarch2025\"}";
		Object payload=Utils.DataForUtils.getTestData("$.payloads.login");
		String path="login";
		Response loginResponse=RestUtils.postRequest(RestUtils.getHeaders(null),payload,path);
		
		/*
		 * 
		 
		//print body 
		loginResponse.then().log().body();
		loginResponse.then().log().all();  // Logs headers, cookies, body, etc.
		
		System.out.println("Response body -------------/n"+loginResponse.getBody().asString());
		String prettyBody = loginResponse.getBody().prettyPrint();  // Formats JSON nicely
		System.out.println(prettyBody);
		
		*/
		
		
		//validate login -schema 
	    loginResponse.then()
	                 .log().body() //print the body first before schema validation
		             .assertThat()
		             .body(matchesJsonSchema(new File(constants1.FileConstants.LOGIN_SCHEMA_PATH)));
		
		token=loginResponse.jsonPath().get("[0].token");

		Assert.assertNotNull(token,"Token should not be null");
		Assert.assertEquals(loginResponse.getStatusCode(),201);

	}
	
	@Test(description="--------getListofUsers------------")
	public void getListofUsers() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="getdata";
		//Response getResponse=RestUtils.getRequest(RestUtils.getHeaders(BaseTest.getToken()),path);
		Response getResponse=RestUtils.getRequest(RestUtils.getHeaders(BaseTest.token),path);
		//validate login -schema 
	    getResponse.then()
	                 .log().body() //print the body first before schema validation
		             .assertThat()
		             .body(matchesJsonSchema(new File(constants1.FileConstants.GETDATA_SCHEMA_PATH)));
	    /*
	     * Since the GET response schema shifts based on prior actions (POST, PUT, etc.), 
	     * Keeps the schema valid even if new fields are injected dynamically after a POST/PUT.
	     * you’ll want to move away from static validation and make it more dynamic while still retaining robustness.
	     * Partial Schema Validation with Flexible Match
If some fields are stable and others fluctuate
	 getResponse.then()
    .assertThat()
    .body("status", equalTo("success"))
    .body("data.id", everyItem(notNullValue()))
    .body("data", hasItem(hasKey("username"))); // instead of whole schema
	     * 
	     * 
	     * */
		
		Assert.assertEquals(getResponse.getStatusCode(),200);
		
	}
	

	
	@Test(description="--------createData------------")
	public void addUserData() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="addData";
		Object payload=Utils.DataForUtils.getTestData("$.payloads.addUser");		
		 
		String payload1 = "{" +
			    "\"accountno\":\"TA-5000917\"," +
			    "\"departmentno\":\"7\"," +
			    "\"salary\":\"90000\"," +
			    "\"pincode\":\"809853\"" +
			"}";
		 
		Map<String, Object> dataMap = new HashMap<>();
		dataMap.put("accountno", "TA-5000927");
		dataMap.put("departmentno", "3");
		dataMap.put("salary", "70000");
		dataMap.put("pincode", "809153");

		Map<String, Object> payloadMap = new HashMap<>();
		payloadMap.put("data", dataMap);

		Gson gson = new Gson();
		String payload2 = gson.toJson(payloadMap);//Map for better JSON serialization:	
		            
		Response createResponse=RestUtils.postRequest(RestUtils.getHeaders(BaseTest.token),payload,path);
		createResponse.then().log().body();
		//validate login -schema 
	    createResponse.then()
	                 .log().body() //print the body first before schema validation
		             .assertThat()
		             .body(matchesJsonSchema(new File(constants1.FileConstants.CREATEDATA_SCHEMA_PATH)));
	    //createResponse.then().log().all();
		System.out.println("Response code: " + createResponse.getStatusCode());
		System.out.println("Response body:\n" + createResponse.getBody().asString());

	
		Assert.assertEquals(createResponse.getStatusCode(),201);

	}
	
	@Test(description="--------UpdateData------------")
	public void udpateUserData() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="updateData";
		Object payload = Utils.DataForUtils.getTestData("$.payloads.updateUser");
		/*
		String payload = "{"
		            + "\"accountno\":\"TA-9000129\","
		            + "\"departmentno\":\"5\","
		            + "\"salary\":\"70002\","
		            + "\"pincode\":\"809153\","    
                    + "\"userid\":\"dzBa1QI505Hu86azldIk\","	
		            + "\"id\":\"dXYylvcHEvq2OFH5lpc9\""
		            + "}";
		            */
		System.out.println("Token used for update request: " + token);
		Response updatePutResponse=RestUtils.putRequest(RestUtils.getHeaders(BaseTest.token),payload,path);
		//validate login -schema 
	    updatePutResponse.then()
	                 .log().body() //print the body first before schema validation
		             .assertThat()
		             .body(matchesJsonSchema(new File(constants1.FileConstants.UPDATEDATA_SCHEMA_PATH)));
		 updatePutResponse.then().log().all(); // Log response to debug if still fails
		Assert.assertEquals(updatePutResponse.getStatusCode(),200);

	}
	
	@Test(description="--------UpdatePartialData------------")
	public void udpateParticularUserData() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="updateData";
		Object payload= Utils.DataForUtils.getTestData("$.payloads.updatePartialDataofaUser");
		
		/*
		String payload = "{"
	            + "\"accountno\":\"TA-5000916\","
	            + "\"departmentno\":\"15\","
	            + "\"salary\":\"70002\","
	            + "\"pincode\":\"809153\","    
                + "\"userid\":\"taGX4XQQfXD3Z76sI1Xn\","	
	            + "\"id\":\"Da80zHoNUYHFpmnnwh8U\""
	            + "}";*/
		System.out.println("Using token: " + BaseTest.token);
		System.out.println("Payload: " + new Gson().toJson(payload));
		Response updatePatchResponse=RestUtils.patchRequest(RestUtils.getHeaders(BaseTest.token), payload, path);
		//validate login -schema 
		updatePatchResponse.then()
	                 .log().body() //print the body first before schema validation
		             .assertThat()
		             .body(matchesJsonSchema(new File(constants1.FileConstants.UPDATEDATA_SCHEMA_PATH)));
		
		 updatePatchResponse.then().log().all();
		Assert.assertEquals(updatePatchResponse.getStatusCode(),200);

	}
	
	@Test(description="--------deleteData------------")
	public void deleteUserData() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="deleteData";
		Object payload=DataForUtils.getTestData("$.payloads.deleteData");
		/*
		String payload = "{\"userid\":\"taGX4XQQfXD3Z76sI1Xn\","	
	            + "\"id\":\"Da80zHoNUYHFpmnnwh8U\""
	            + "}";
		*/
		Response deleteResponse=RestUtils.deleteRequest(RestUtils.getHeaders(BaseTest.token),payload,path);
		deleteResponse.then()
        .log().body() //print the body first before schema validation
        .assertThat()
        .body(matchesJsonSchema(new File(constants1.FileConstants.DELETEDATA_SCHEMA_PATH)));
		Assert.assertEquals(deleteResponse.getStatusCode(),200);

	}
	
	
	
	
	
	

}
