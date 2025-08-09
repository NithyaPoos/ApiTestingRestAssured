package RestAssuredDemoTest;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.gson.Gson;

import Utils.RestUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class NegativeScenariosTest extends BaseTest{

	@Test(description="-----------InValidCredentialsLoginTest-------------")
	public void invaliloginIntoApp() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		//String payload="{\"username\":\"may2025.Nithya@tekarch.com\",\"password\":\"Tekarch2025\"}";
		Object payload=Utils.DataForUtils.getTestData("$.payloads.invalidlogin2");
		String path="login";
		Response invalidloginResponse=RestUtils.postRequest(RestUtils.getHeaders(null),payload,path);
		System.out.println("status code ::--------"+invalidloginResponse.getBody().toString());
		//		//validate login -schema 
		//	    loginResponse.then()
		//	                 .log().body() //print the body first before schema validation
		//		             .assertThat()
		//		             .body(matchesJsonSchema(new File(constants.FileConstants.LOGIN_SCHEMA_PATH)));

		//token=loginResponse.jsonPath().get("[0].token");

		//Assert.assertNotNull(token,"Token should not be null");
		Assert.assertEquals(invalidloginResponse.getStatusCode(),401);
		String token = invalidloginResponse.jsonPath().getString("token");
		Assert.assertNull(token); // or Assert.assertTrue(token.isEmpty());
		String status = invalidloginResponse.jsonPath().getString("status");
		Assert.assertEquals(status, "username and password is incorrect");
		if (invalidloginResponse.getStatusCode() == 201) {
			Assert.fail("Login succeeded with invalid credentials");
		}
	}

	@Test(description="-----------InValidCredentialsLoginTest2-------------")
	public void invaliloginIntoApp2() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		//String payload="{\"username\":\"may2025.Nithya@tekarch.com\",\"password\":\"Tekarch2025\"}";
		Object payload=Utils.DataForUtils.getTestData("$.payloads.invalidlogin1");
		String path="login";
		Response invalidloginResponse=RestUtils.postRequest(RestUtils.getHeaders(null),payload,path);
		System.out.println("status code ::--------"+invalidloginResponse.getBody().toString());
		Assert.assertEquals(invalidloginResponse.getStatusCode(),401);
		String token = invalidloginResponse.jsonPath().getString("token");
		Assert.assertNull(token); // or Assert.assertTrue(token.isEmpty());
		System.out.println("Raw Response:------------ " + invalidloginResponse.asPrettyString());
		String status = invalidloginResponse.jsonPath().getString("status");
		Assert.assertEquals(status, "username and password is incorrect");
		if (invalidloginResponse.getStatusCode() == 201) {
			Assert.fail("Login succeeded with invalid credentials");
		}
		if (invalidloginResponse.getStatusCode() == 201 || token != null) {
			Assert.fail("Expected login failure, but received token: " + token);
		}



	}


	@Test(description="--------EXpiredFakeToken_LogoutTest------------")
	public void logoutTest_withExpiredFakeToken() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="logout";
		// Assuming the logout expects token in the payload
		//		    String payload = "{"
		//		            + "\"token\":\"" + BaseTest.token + "\""
		//		            + "}";
		String fakeToken = "invalid_token_123456";
		String payload = "{ \"token\": \"" + fakeToken + "\" }";
		Response logoutFakeTokenResponse=RestUtils.postRequest(RestUtils.getHeaders(fakeToken),payload,path);

		Assert.assertEquals(logoutFakeTokenResponse.getStatusCode(), 401,
				"Expected 401 Unauthorized for invalid token");
		String status = logoutFakeTokenResponse.jsonPath().getString("status");
		Assert.assertEquals(status, "token is invalid");


		// Optional: Ensure no new token is issued
		String returnedToken = logoutFakeTokenResponse.jsonPath().getString("token");
		Assert.assertNull(returnedToken, "Response should not contain a new token");


	}


	@Test(description="--------createData_WithoutMandatoryField_MissingPincode------------")
	public void addUserData_skipMandatoryField() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="addData";
		//Object payload=Utils.DataForUtils.getTestData("$.payloads.addUser");		

		Map<String, Object> payload = new HashMap<>();
		payload.put("accountno", "TA-5000906");
		payload.put("salary", "87878");
		payload.put("departmentno", "9"); // Missing "pincode"
		Response createResponse=RestUtils.postRequest(RestUtils.getHeaders(BaseTest.token),payload,path);
		createResponse.then().log().body();
		System.out.println("Response code: " + createResponse.getStatusCode());
		System.out.println("Response body:\n" + createResponse.getBody().asString());

		createResponse.then()
		.statusCode(anyOf(equalTo(200), equalTo(503)))
		.body(anyOf(
				containsString("pincode"),
				containsString("Service Unavailable"),
				containsString("undefined")
				));

		//Assert.assertEquals(createResponse.getStatusCode(),200);

		//		    // Validate response body contains specific error using Hamcrest
		//		    createResponse.then().body(containsString("pincode"))
		//		                              .body(containsString("undefined"))
		//		                              .body(containsString("not a valid Firestore document"));

	}


	@Test(description="--------createData_AddorRemoveComma------------")
	public void addUserData_AddorRemoveComma() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="addData";
		//Object payload=Utils.DataForUtils.getTestData("$.payloads.addUser");	
		//UnexpectedToken
		String payload = "{ \"accountno\": \"TA-5000906\", \"salary\": \"87878\" }"; // remove or add comma to break it
		Response createResponse=RestUtils.postRequest(RestUtils.getHeaders(BaseTest.token),payload,path);
		createResponse.then().log().body();
		System.out.println("Response code: " + createResponse.getStatusCode());
		System.out.println("Response body:\n" + createResponse.getBody().asString());


		//Assert.assertEquals(createResponse.getStatusCode(),200);
		createResponse.then()
		.statusCode(anyOf(equalTo(200), equalTo(503)))
		//.statusCode(200) // If API returns success code despite failure inside body
		.body(containsString("departmentno"))
		.body(containsString("undefined"))
		.body(containsString("not a valid Firestore document"));                         // expected failure

	}

}
