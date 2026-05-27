package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngDemo {
	private static final String groups = null;
	@BeforeTest
	public void setUp()
	{
		System.out.println("Browser Opening");
	
	}
	@BeforeMethod
	public void appLnch()
	
	{
		System.out.println("URL Loading");
	}
	@Test(priority=2,enabled=true,groups="smoke")
	public void test1()
	{
		System.out.println("Test1");
	}
	@Test(priority=3,dependsOnMethods="test1")
	public void test2() {
		
	System.out.println("Test2");	
	}
	@Test(priority=1,invocationCount=3)
	public void test3()
	{
	System.out.println("test3");	
	}
	@Test(groups="smoke")
	public void test4()
	{
	System.out.println("test 4");	
	}
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("Report generation");
	}
	@AfterTest
	public void tearDown()
	{
	
		System.out.println("browser closing");
	}
}
