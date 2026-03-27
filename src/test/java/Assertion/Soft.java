package Assertion;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
//import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNull;
//import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft {
	public static WebDriver driver= null ;
	@Test
	public void main() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		soft.assertNull(driver,"it's doesnot contain null");
		System.out.println("it contains null ");
		String expected_url = "https://demowebshop.tricentis.com";
		 driver = new ChromeDriver();
		 soft.assertNotNull(driver,"contains null");
		 System.out.println();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String actual_url = driver.getCurrentUrl();
		soft.assertEquals(actual_url,expected_url);
		System.out.println(" i am in dws ");
//		soft.assertNotEquals(actual_url,expected_url);
		System.out.println(" i am in dws ");
	    WebElement excellent  = driver.findElement(By.id("pollanswers-1"));
	    excellent.click();
//	    soft.assertTrue(excellent.isSelected(),"excellent radio button is  not selected ");
	    soft.assertFalse(excellent.isSelected(),"excellent radio button is selected ");
	    System.out.println("excellent radio button is not  selected ");	
	    soft.assertAll();
	}

}