package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/Pet_Features", 
                 glue= {"pet_StepDefinitions"},
                 //tags ="@UserOperationsInPetStore",
                	tags=	 "@PetStoreOrder",
                 plugin= {"pretty",
                		 "html:target/cucumber-reports.html"},
                 monochrome =true,
                 publish = true)

public class TestRunner extends AbstractTestNGCucumberTests{
	
	

}
