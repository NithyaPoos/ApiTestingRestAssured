package RestAssuredDemoTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import Utils.DataUtils;
import Utils.RestUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BaseTest {
	
	
	    protected static String token = null;
	    
	    @BeforeClass
	    public void setup() {
	        if (token == null) {
	            token = getToken(); // assign once before tests
	        }
	    }

	    public static String getToken() {
	        
	            RestAssured.baseURI = "https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";

	            Object payload = Utils.DataForUtils.getTestData("$.payloads.login");
	            String path = "login";

	            Response loginResponse = RestUtils.postRequest(RestUtils.getHeaders(null), payload, path);
	            loginResponse.then().log().all(); // helpful for debugging

	            token = loginResponse.jsonPath().get("[0].token");
	            Assert.assertNotNull(token, "Token is null after login");  
	            if (token == null) {
	                throw new RuntimeException("Token is null after login. Check credentials and endpoint.");
	            }
	        
	        return token;
	    }
	}

	/*
	String token=null;

	public static String getToken() {
		 
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		
		Object payload=Utils.DataForUtils.getTestData("$.payload.login");
		//String payload="{\"username\":\"mithun@ta.com\",\"password\":\"mithun\"}";
		String path="login";
		Response loginResponse=RestUtils.postRequest(RestUtils.getHeaders(null),payload,path);
	    String token=loginResponse.jsonPath().get("[0].token");
	    
		return token;
	}
*/
	


