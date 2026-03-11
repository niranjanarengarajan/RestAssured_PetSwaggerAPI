package pet_StepDefinitions;


import io.cucumber.java.en.*;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import java.io.IOException;

import org.testng.Assert;

import basicRequest_building.User_Payload;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import spec_builder.SpecBuilderClass;
import utilities.TestContext;



public class PetUser_Step {
	SpecBuilderClass SpecBuilder = new SpecBuilderClass();
	RequestSpecification req;
	//ResponseSpecification resSpec;
	//Response response;
	RequestSpecification getReq;
	RequestSpecification updateReq;
	String username;
	
	
private final TestContext context; // Private: Only this class can use this suitcase, suitcase which stores all responses
	
	// picocontainer automatically gives context here
	public PetUser_Step(TestContext context) {
		this.context = context;
	}
	
	@Given("Create user with valid user Payload")
	public void create_user_with_valid_user_payload() throws IOException {
	    
		 req =given().spec(SpecBuilder.requestSpecification()).body(User_Payload.AddUserPayload());
		
		 
	}

	@When("Send HTTP request {string} with {string} to create User")
	public void send_http_request_with_to_create_user(String string, String string2) {
		
		
		
		context.response =  req.when().post("/user").then().spec(SpecBuilder.responseSpecification()).extract().response();
	    
	}
	
	@Then("Verify statuscode as {int}")
	public void verify_statuscode_as(Integer expectedCode) {
		//String  resp = context.response.asString();
//		JsonPath js = new JsonPath(resp);
//		String userId = js.getString("message");
//		System.out.println(userId);
		
		int ActuslStatusCode =context.response.getStatusCode();
		String statusline = context.response.getStatusLine();
		System.out.println(statusline);
		Assert.assertEquals(ActuslStatusCode, expectedCode);
		System.out.println(ActuslStatusCode);
		//System.out.println(resp);
		
		
		
	}

	@Given("Sets Get request for user with valid UserName")
	public void sets_get_request_for_user_with_valid_user_name() throws IOException {
		
		getReq = given().spec(SpecBuilder.requestSpecification());
		
	   	}

	@When("Send HTTP request {string} with {string}")
	public void send_http_request_with(String string, String string2) {
		
		
	  context.response = getReq.when().get("/user/jhon").then().spec(SpecBuilder.responseSpecification()).extract().response();
	  String  resp = context.response.asString();
		JsonPath js = new JsonPath(resp);
		username = js.getString("username");
	  
	  
	}

	@Given("Sets Put request to update UserName")
	public void sets_put_request_to_update_user_name() throws IOException {
		
		updateReq = given().spec(SpecBuilder.requestSpecification()).body(User_Payload.updatePayload());
	}

	@When("Send HTTP request {string} with {string} to update User")
	public void send_http_request_with_to_update_user(String string, String string2) {
		
		
		context.response = updateReq.when().put("/user/"+username+"").then().spec(SpecBuilder.responseSpecification()).extract().response();
		
	}

	@Given("Sets delete request to delete user")
	public void sets_delete_request_to_delete_user() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("Send HTTP request {string} with {string} to delete User")
	public void send_http_request_with_to_delete_user(String string, String string2) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}


}