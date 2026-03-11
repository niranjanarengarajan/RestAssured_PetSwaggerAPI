package basicRequest_building;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class PostRequest_RestAssured {

	public static void main(String args[]) {

		RestAssured.baseURI = "https://petstore.swagger.io/v2";
		String res = given().log().all().header("Content-Type", "application/json").body(User_Payload.AddUserPayload())
				.when().post("/user").then().assertThat().contentType("application/json").extract().response()
				.asString();

		System.out.println(res);

		JsonPath jsResponse = new JsonPath(res);
		String userId = jsResponse.getString("message");
		System.out.println(userId);

		// update user
	   String updateResponse =  given().log().all().header("Content-Type", "application/json")
				.body("{\r\n" + "  \"id\": " + userId + ",\r\n" + "  \"username\": \"peter\",\r\n"
						+ "  \"firstName\": \"string\",\r\n" + "  \"lastName\": \"string\",\r\n"
						+ "  \"email\": \"peter35@gmail.com\",\r\n" + "  \"password\": \"string\",\r\n"
						+ "  \"phone\": \"6587942584\",\r\n" + "  \"userStatus\": 0\r\n" + "}")
				.when().put("/user/jhon").then().assertThat().contentType("application/json").extract().response()
				.asString();

		
		  JsonPath jsUpdateResponse = new JsonPath(updateResponse); String
		  validationCode = jsUpdateResponse.get("code");
		  System.out.println(validationCode);
		 

		
		  //Get user
		  
		  String getUser =
		  given().log().all().header("Content-Type","application/json").when().get(
		  "/user/peter").
		  then().assertThat().contentType("application/json").extract().response().
		  asString();
		  
		  JsonPath js2response = new JsonPath(getUser);
		  
		  String updatedemail =js2response.getString("email");
		  
		  System.out.println(updatedemail);
		 

	}

}
