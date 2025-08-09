package RestAssuredDemoTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import Utils.RestUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;
public class LogoutTest extends BaseTest {

	@Test(description="--------LogoutTest------------")
	public void logoutTest() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="logout";
		 // Assuming the logout expects token in the payload
	    String payload = "{"
	            + "\"token\":\"" + BaseTest.token + "\""
	            + "}";
		Response logoutResponse=RestUtils.postRequest(RestUtils.getHeaders(BaseTest.getToken()),payload,path);
		
		Assert.assertEquals(logoutResponse.getStatusCode(),200);
		
		String status = logoutResponse.jsonPath().getString("status");
		Assert.assertEquals(status, "success");

		String tokenInResponse = logoutResponse.jsonPath().getString("token");
		Assert.assertNull(tokenInResponse, "Logout response should not contain a valid token");


	}
}

/*
 * *
 * 
Category	:Sample Test Case Description
Login	::Invalid login, missing password, expired session
Add User	::Missing fields, duplicate user, invalid format
Update User::	Partial update, unauthorized update, invalid id
Delete User	::Delete twice, unauthorized delete, empty payload
Get User Lists	::Schema validation, filter-based fetch, token check
Security Negative Tests::	SQL/script injection, missing headers, bad tokens
 * -------------------------------------------------------
 Authentication & Session Flow 
 Invalid login: Wrong password or non-existent user.

Session timeout: Validate behavior when session expires.

Token reuse: Try using an expired token for any request.

Login with locked/inactive user (if supported).
--------------------------------------------------------
Add User
Add user with missing mandatory fields.

Add duplicate user data (e.g., same account number).

Add with invalid data types (e.g., string for salary).
------------------------------------------------------------
Update User
Update with partial fields (e.g., only salary).

Update with invalid userid or id.

Update using another user’s credentials (authorization test).
-----------------------------------------------------------------
Delete User
Delete user twice (validate response on 2nd attempt).

Delete with invalid or missing id.

Delete without a token
----------------------------------------------------------------
Get Data
Fetch data with valid/invalid token.

Fetch specific user with valid/invalid id.

Search/filter by department/salary (if supported).

Pagination check (if large data set is split).
------------------------------------------------------------------

Schema, Format, and Validation
Validate consistent API response schema for all endpoints.

JSON structure for success and error payloads.

Status codes returned on edge cases (e.g., 400, 401, 403, 404, 500).
----------------------------------------------------------------
Security & Negative Testing
SQL/Script injection in inputs (test sanitization).

Missing headers (Content-Type, Token) test.

Invalid method (e.g., send PATCH to addUser)
-------------------------------------------------------------
Miscellaneous Functional
Logout without login (check graceful error).

Re-login after logout and reuse same token.

Stress test: add/update/delete multiple users rapidly.
------------------------------------------------------------------

 * 
 * */
 