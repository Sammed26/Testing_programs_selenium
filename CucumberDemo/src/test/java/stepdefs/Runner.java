package stepdefs;


import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src/test/resources/features/login.feature"}, 
				glue = {"stepdefs", "hooks"},
				plugin = {"pretty", "html:src/test/resources/reports/loginDWS.html"})
public class Runner extends AbstractTestNGCucumberTests {
	
}




/*
 
 	- Negative testing in cucumber
 	- conditional / executing specific scenario by using tags
 	- passing/ retrieving data using sql (end to end testing)
 	- apply oops in normal testing project
 	- collection frameworks
 	- extend reports in testng
 	- thread wise execution
 	- kafka testing for event driven testing
 	- AI testing intro 
 	- cloud testing intro
 	- security testing intro
 	- intro about diff. domains in testing
 	
 
 
 */
