package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;

public class Hooks {
	
	@BeforeAll
	public static void beforeAllMethod()
	{
		System.out.println("BeforeAll");
	}
	
	@AfterAll
	public static void afterAllmethod()
	{
		System.out.println("AfterAll");
	}
	
	@Before
	public void beforeMethod()
	{
		System.out.println("Before");
	}
	
	@After
	public void aftermethod()
	{
		System.out.println("After");
	}
	
	@BeforeStep
	public void beforeStepMethod()
	{
		System.out.println("BeforeStep");
	}
	
	@AfterStep
	public void afterStepmethod()
	{
		System.out.println("AfterStep");
	}
	
	
	
}
