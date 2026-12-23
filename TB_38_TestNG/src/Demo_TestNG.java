import org.testng.annotations.Test;

public class Demo_TestNG {

	/*
		TestNG
			- Test Next Generation
			- It is testing framework for java application
			- TestNG provides different annotations for different level of Testing
			- It supports grouping concepts
			- we can perform parallel testing by using TestNG
			- we can easily integrate with maven and CICD pipeline
			- It provides assertions and reporting features
			- It also provides include and exclude concepts
	
		
		How to intall TestNG
			- install TestNG
				help -> marketplace -> search TestNG -> click on install
										OR
				help -> install new software -> search for TestNG -> click on install
	
		How to use TestNG in current project
			- right click on project -> build path -> configure build path -> under library 
				click on classpath -> add library -> select TestNG and add it
	
		How to Run TestNG class
			- right click -> run as -> TestNG test
	
	*/
	
	
	@Test
	public void testMethod1()
	{
		System.out.println("inside test Method 1");
	}
	
	@Test
	public void testMethod2()
	{
		System.out.println("inside test method 2");
	}
}
