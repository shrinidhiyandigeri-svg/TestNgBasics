package basicScripts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseTest {
	@BeforeSuite
public void launchDB() {
	System.out.println("Database is launched-@BeforeSuite");
}
	@AfterSuite
	public void terminateDB() {
		System.out.println("Database is terminated-@AfterSuite");
	}
	@BeforeTest
	public void CreateTestData() {
		System.out.println("testdata is created-@BeforeTest");
	}
	@AfterTest
	public void terminateTestData() {
		System.out.println("testdata is terminated-@AfterTest");
	}
	@BeforeClass
	public void ConfigureBrowserOptions() {
		System.out.println("Configured Browser options-@BeforeClass");
	}
	@AfterClass
	public void terminateBrowserOptions() {
		System.out.println("terminated Browser options-@AfterClass");
	}
	@BeforeMethod
	public void m1() {
		System.out.println("execution before-@BeforeMethod");
	}
	@AfterMethod
	public void m2() {
		System.out.println("execution after=@AfterMethod");
	}
}
