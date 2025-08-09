package pojoclasses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AddUserPojo 
{
	private String accountNo;
	private String departmentNo;
	private String salary;
	private String pincode;
	private String userid;
	private String id;
	
	@JsonIgnoreProperties(ignoreUnknown = true)
	public AddUserPojo() {
	    // required for Jackson deserialization
	}
	public AddUserPojo(String accountNo,String departmentNo,String salary,String pincode) 
	{
	this.accountNo=accountNo;
	this.departmentNo=departmentNo;
	this.salary=salary;
	this.pincode=pincode;
	}
	
	@JsonProperty("accountno")
	public String getAccountNo() {
		return accountNo;
	}
	@JsonProperty("departmentno")
	public String getDepartmentNo() {
		return departmentNo;
	}
	
	public String getSalary() {
		return salary;
	}
	
	public String getPincode() {
		return pincode;
	}
	
	@JsonProperty("userid")
	public String getUserid() {
	    return userid;
	}

	@JsonProperty("id")
	public String getId() {
		 return id;
	}
	
}
