package spec_builder;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import utilities.GenericMethods;

public class SpecBuilderClass {
	
	//GenericMethods commonMethod = new GenericMethods();
	public static RequestSpecification request;
	public static ResponseSpecification resSpec;
		
	public static RequestSpecification requestSpecification() throws IOException {
		
		if (request ==null) {
		PrintStream logs = new PrintStream(new FileOutputStream("logging.txt")); //why FIS-- this FileOutputStream has the ability to get all the requests and push them into a file
		// Why PrintStream -- we need to create print stream object for PrintStreamclass which will print the log. But we need to tell where it has to print 
		//as console or as in file 
		 request = new RequestSpecBuilder().setBaseUri(GenericMethods.getProperty("baseUrl"))
				.addFilter(RequestLoggingFilter.logRequestTo(logs)) //Why Filter --this filter will be applied the object request, 
				.addFilter(ResponseLoggingFilter.logResponseTo(logs))//the object will have the knowledge of logging filter, 
				.setContentType(ContentType.JSON).build();			 //so we can see all the requests and response in log-- for  our knowledge 
		return request;	
		}
		return request;
		
	}
	
	public static ResponseSpecification responseSpecification() {
		if (resSpec == null) {
		resSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		}
		return resSpec;
		
		
	}
	
	
	

}
