package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.concurrent.ThreadLocalRandom;

import resources.Api_Endpoints;

public class GenericMethods {
	private TestContext context;
	
	public GenericMethods(TestContext context) {
		this.context= context;
	}

	public static String getProperty(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream fileInput = new FileInputStream(
				"C:\\Users\\Niranjana_Office\\OneDrive\\SDET-159Niranj\\RestAssured_API\\src\\test\\resources\\Config.properties");
//FileOutputStream -- to write something into it which we used in logging
//FileInputStream -- which is to read some property from file to use in methods
		prop.load(fileInput);
		return prop.getProperty(key);

	}

//data generation
// generate random Id
	public long getRandomId() {
		return ThreadLocalRandom.current().nextLong(1, 11);
	}

	public long getPetId() {
		return ThreadLocalRandom.current().nextLong(10, 999);
	}

	public int getQuantity() {
		return ThreadLocalRandom.current().nextInt(1, 11);
	}

	public String getShipDate() {
		// this to get future date of format iso 8601
		int randomDays = ThreadLocalRandom.current().nextInt(3, 6);
		return ZonedDateTime.now().plusDays(randomDays).format(DateTimeFormatter.ISO_INSTANT);
	}

	
	  public void executeRequest(String method, String endpoint) { 
		  
	  
	  Api_Endpoints apiEndPoint = Api_Endpoints.valueOf(endpoint); 
	  System.out.println(apiEndPoint.getApiEndpoints());
	  String resourcePath = apiEndPoint.getApiEndpoints();
	  
	  if (method.equalsIgnoreCase("Post"))
	  		{ context.response = context.request.when().post(resourcePath);} 
	  else if (method.equalsIgnoreCase("Get")) 
	  		{ context.response = context.request.pathParam("orderId", context.orderId).when().get(resourcePath);} 
	  else if
	  		(method.equalsIgnoreCase("Delete")) 
	       { context.response = context.request.pathParam("orderId", context.orderId).when().delete(resourcePath); }
	  
	  }
	 

}
