package Listerners;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;
@Listeners(com.crm.Listeners.TakeScreenshotWithListerners.class)
public class TestCasesWithScreenshot extends  DwsLogin {
	@Test(priority = 0)
	public void m1(){
		System.out.println("main1");
	}
	@Test(priority = 1)
	public void m2(){
		System.out.println("main2");
		fail();
	}
	@Test(priority = 2,dependsOnMethods = "m2")
	public void m3(){
		System.out.println("main3");
	}

}
														