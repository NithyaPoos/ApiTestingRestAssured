package RestAssuredDemoTest;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.google.gson.Gson;
import com.jayway.jsonpath.JsonPath;

import Utils.RestUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojoclasses.AddUserPojo;

public class AddUserPojoTest extends BaseTest{
	@Test(description="-----------ValidCredentialsLoginTest-------------")
	public void addUserRequest() throws JsonProcessingException {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		/*
		 * multiple ways to pass payload 
		 * String payload1 = "{" +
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
		*/
		//Object payload=Utils.DataForUtils.getTestData("$.payloads.addUser");
		AddUserPojo userpojo=new AddUserPojo("AC-23C1231","IT","88888","909121");
		ObjectMapper obm=new ObjectMapper();
		obm.setPropertyNamingStrategy(PropertyNamingStrategies.LOWER_CASE);
		String payload=obm.writeValueAsString(userpojo);
		System.out.println("Pojo Payload----------------------::"+payload);
		String path="addData";
		Response adduserResponse=RestUtils.postRequest(RestUtils.getHeaders(BaseTest.token),payload,path);
		System.out.println("Response in Pretty String format ::"+adduserResponse.getBody().asPrettyString());
		Assert.assertEquals(adduserResponse.getStatusCode(),201);

	}
	@Test(description="--------getListofUsers------------")
	public void getaUserPojoReq() {
		RestAssured.baseURI="https://us-central1-qa01-tekarch-accmanager.cloudfunctions.net/";
		String path="getdata";
		//Response getResponse=RestUtils.getRequest(RestUtils.getHeaders(BaseTest.getToken()),path);
		Response getResponse=RestUtils.getRequest(RestUtils.getHeaders(BaseTest.token),path);
		
	String user=JsonPath.read(getResponse.getBody().asString(),"$[0]").toString();
	System.out.println("Get/read/retrieve details of first User from a list of Users :: "+user);
		
	// Deserializing first user in the response array
    AddUserPojo firstUser = getResponse
        .then()
        .extract()
        .jsonPath()
        .getObject("[0]", AddUserPojo.class);

    // Validation & Logging
    //getObject("[0]", AddUserPojo.class)-pulls out the first element from the array response and converts it directly into your POJO
   // When Jackson does deserialization, it needs:Either a public no-arg constructor Or a delegate/property-based constructor annotated with @JsonCreator
    System.out.println("Deserialized User :: " + firstUser.getAccountNo() + ", " +
                       firstUser.getDepartmentNo() + ", " + firstUser.getSalary() + ", " +
                       firstUser.getPincode());
		Assert.assertEquals(getResponse.getStatusCode(),200);
		/*
		 List<AddUserPojo> users = getResponse
    .then()
    .extract()
    .jsonPath()
    .getList("data", AddUserPojo.class);
		 * */
		
	}

}
