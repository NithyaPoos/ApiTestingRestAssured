package Utils;

import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class RestUtils {

	public static Response postRequest(HashMap<String,String> headers,String payload,String endpointPath) {

		return RestAssured.given().headers(headers).when().body(payload).post(endpointPath);

	}

	public static Response postRequest(HashMap<String,String> headers,Object payload,String endpointPath) {

		return RestAssured.given().headers(headers).when().body(payload).post(endpointPath);

	}
//	public static Response postRequest(HashMap<String,String> headers, Object payload, String endpointPath) {
//	    return RestAssured.given()
//	            .headers(headers)
//	            .contentType("application/json")
//	            .accept("application/json")
//	            .body(payload)  // Let Rest Assured do the serialization
//	            .post(endpointPath);
//	}

	
	public static Response postRequest(Header headers,Object payload,String endpointPath) {

		return RestAssured.given().header(headers).when().body(payload).post(endpointPath);

	}
	
	public static Response postRequest(Headers headers,String payload,String endpointPath) {

		return RestAssured.given().headers(headers).when().body(payload).post(endpointPath);

	}

	public static Response getRequest(HashMap<String,String> headers,String endpointPath) {

		return RestAssured.given().headers(headers).when().get(endpointPath);

	}
	public static Response putRequest(HashMap<String,String> headers,Object payload,String endpointPath) {

		return RestAssured.given().headers(headers).when().body(payload).put(endpointPath);

	}

	public static Response patchRequest(HashMap<String,String> headers,Object payload,String endpointPath) {

		return RestAssured.given().headers(headers).when().body(payload).patch(endpointPath);

	}

	public static Response deleteRequest(HashMap<String,String> headers,Object payload,String endpointPath) {

		return RestAssured.given().headers(headers).when().body(payload).delete(endpointPath);

	}
	
	public static HashMap<String, String> getHeaders(String token)
	{
		//Map for headers
				HashMap<String,String> headers=new HashMap<>();
				headers.put("content-type","application/json");
				if(token!=null)
				{
				headers.put("Token",token);
				//headers.put("Authorization", "Bearer " + token);
				}
		    return headers;
	}


}
