package basicRequest_building;

import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

public class Petstore_gemini {
	
	public static void main (String[]args) {
		
	String BASE_URI = "https://petstore.swagger.io/v2";
		
	  String createdUsername = given()
	            .contentType(ContentType.JSON)
	            .body(User_Payload.AddUserPayload())
	        .when()
	            .post(BASE_URI + "/user")
	        .then()
	            .statusCode(200) // Petstore API returns 200 for successful creation
	            .extract().asString();
	           // .path("username"); // Extract the username to use in the next request
	  
	  System.out.println(createdUsername);
	  
	  JsonPath js = new JsonPath(createdUsername);
	 String response = js.get("username");
	  System.out.println(response);
	}
	  

}
