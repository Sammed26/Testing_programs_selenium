package com;

public class Framework {

	public static void main(String args[])
	{
		/*
			Framework
				- predefined structure, set of guidelines
				
			Pre-requisites
				- Project Management Tool
					maven 
				- Test Execution Tool
					TestNg, Junit
				- Logger Tool
					Log4j
				- Data Sources
					Excel, XML, Properties File, Data Provider
				- Design Pattern
					Pom (with or without Page Factory)
			
			
			Selenium Frameworks
				1) Data Driven Framework
				2) Keyword Driven Framework
				3) Hybrid Framework
				4) Test Driven Framework
				
				
			BDD ( Behavior Driven Development )
				- it mainly deals with behavior of application.
				- all requirements are written in English like language (Gherkins Language) 
				- helps all teams in easy understanding of requirements
			
			CUCUMBER
				- it is a test execution tool used to implement BDD framework
				- it can be easily integrated with maven and jenkins
				- used for project which has UAT on priority
				- UAT level test scenerio's are written in features file.
				
			1) Features file
				- login.feature
				- it provides the client understanding as the application code uses gherkins language.
				- Given, When, Then, And, But
				Given = we mention pre-requirements here
				When = condition is checked
				Then = outcome
				And = used to combine two similar statements.
						ex. Given username is passed as "sam"
							Given password is passed as "sam@123"
									incorrect ^
									
							Given username is passed as "sam"
							And password is passed as "sam@123"
				But = used for true or false
				
				
				// login feature file
				
				Feature: Testing Login Feature of demo web shop
				Scenerio: Login Functionality
				
				Given User navigate to demo web shop site
				When User entered correct login username as "sammed"      ===== step
				And User entered correct login password as "sammed12"     ===== step
				And User click on Login Button
				Then Login Success
				And Login page should be displayed
					
							
			
			Hooks in cucumber
				- this are special methods that runs automatically before or after each scenerio, feature,
					or step.
					
				1) Before
					- runs before every Scenario
				2) After
					- runs after every Scenario
				3) BeforeStep
					- runs before every step 
				4) AfterStep
					- runs after every step
				5) BeforeAll
					- once per run but before
					- should be static
				6) AfterAll
					- once per run but after
					- should be static
		
		 */
	}
	
}
