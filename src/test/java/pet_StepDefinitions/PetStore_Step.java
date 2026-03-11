package pet_StepDefinitions;

import java.io.IOException;

import java.util.Map;



import io.cucumber.java.en.*;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import request_POJO.PetStore_Order_Pojo;
import resources.Api_Endpoints;
import spec_builder.SpecBuilderClass;
import utilities.GenericMethods;
import utilities.TestContext;

import static io.restassured.RestAssured.given;

public class PetStore_Step {
//	RequestSpecification OrderRequest;
//	RequestSpecification getReqOrder;
//	RequestSpecification deleteReqOrder;
	//Response response;
	
	private final TestContext context; // Private: Only this class can use this suitcase, suitcase which stores all responses
    private final GenericMethods generic;
    //private final SpecBuilderClass specBuilder;
		
	public PetStore_Step(TestContext context, GenericMethods generic) { // picocontainer automatically gives context here
		this.context = context;
		this.generic = generic;
		//this.specBuilder = specBuilder;
	
	}
	
	PetStore_Order_Pojo orderPojo = new PetStore_Order_Pojo();
	//SpecBuilderClass SpecBuilder = new SpecBuilderClass();

@Given("create order with following details")
public void create_order_with_following_details(io.cucumber.datatable.DataTable dataTable) throws IOException {
	//Map<String, String> postBody = dataTable.asMap(String.class, String.class);
	// to get data from gherkin table
	Map<String, String> row = dataTable.asMaps().get(0);
	// when it is list of rows from dataTable we should use List<map<String, String>> 
	orderPojo.setId(generic.getRandomId());
	orderPojo.setPetId(generic.getPetId());
	orderPojo.setQuantity(generic.getQuantity());
	orderPojo.setShipDate(generic.getShipDate());
	orderPojo.setStatus(row.get("status"));
	orderPojo.setComplete(Boolean.parseBoolean(row.get("complete")));
	
	context.request = given().spec(SpecBuilderClass.requestSpecification()).body(orderPojo);
	
}

@When("sends http request {string} with endpoint {string} to create order")
public void sends_http_request_with_endpoint_to_create_order(String method, String endpoint) {
//	
//	Api_Endpoints apiEndPoint = Api_Endpoints.valueOf(endpoint);
//	System.out.println(apiEndPoint.getApiEndpoints());
//	
//	context.response = context.request.when().post(apiEndPoint.getApiEndpoints())
//			           .then().spec(SpecBuilder.responseSpecification()).extract().response();
//	context.orderId = context.response.jsonPath().getInt("id");
//	System.out.println(context.orderId);
	
	generic.executeRequest(method, endpoint);
	context.response = context.response.then().extract().response();
	context.orderId = context.response.jsonPath().getInt("id");
	System.out.println(context.orderId);
}

@Given("Get purchase order with valid orderId")
public void get_purchase_order_with_valid_order_id() throws IOException {
	
	context.request = given().spec(SpecBuilderClass.requestSpecification());
}

@When("Sends HTTP request {string} with {string} to get order")
public void sends_http_request_with_to_get_order(String method, String endpoint) {
	generic.executeRequest(method, endpoint);
//	context.response = context.request.when().pathParam("orderId", context.orderId).get(apiEndPoint.getApiEndpoints()+"{orderId}")
//			           .then().spec(SpecBuilder.responseSpecification()).extract().response();
//	
	
	context.response = context.response.then().extract().response();
	
}
    

@Given("Delete purchase order for created orderId")
public void delete_purchase_order_for_created_order_id() throws IOException {
	context.request = given().spec(SpecBuilderClass.requestSpecification());
    
}

@When("Sends HTTP request {string} with {string} to delete")
public void sends_http_request_with_to_delete(String method, String endpoint) {
	Api_Endpoints apiEndPoint = Api_Endpoints.valueOf(endpoint);
//	context.response = context.request.when().pathParam("orderId", context.orderId).delete(apiEndPoint.getApiEndpoints()+"{orderId}")
//			           .then().spec(SpecBuilderClass.responseSpecification()).extract().response();
//	
	generic.executeRequest(method, endpoint);
    
}



}
