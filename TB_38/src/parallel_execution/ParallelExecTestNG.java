package parallel_execution;

import org.testng.annotations.Test;

public class ParallelExecTestNG {

	@Test
	public void testMethod1()
	{
		System.out.println(">>>>>>> inside testMethod1 -> " + Thread.currentThread().getName());
	}
	
	@Test
	public void testMethod2()
	{
		System.out.println(">>>>>>> inside testMethod2 -> " + Thread.currentThread().getName());
	}
	
	@Test
	public void testMethod3()
	{
		System.out.println(">>>>>>> inside testMethod3 -> " + Thread.currentThread().getName());
	}
	
	@Test
	public void testMethod4()
	{
		System.out.println(">>>>>>> inside testMethod4 -> " + Thread.currentThread().getName());
	}
	
	@Test
	public void testMethod5()
	{
		System.out.println(">>>>>>> inside testMethod5 -> " + Thread.currentThread().getName());
	}
	
}
