package Assertion;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class DWS1 {
	    @Test
	    public void RadioButtons() {

	        WebDriver driver = new ChromeDriver();
	        SoftAssert s1 = new SoftAssert();

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.manage().window().maximize();

	        // Login
	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("sherlin@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("Sherlin@123");
	        driver.findElement(By.cssSelector("input.login-button")).click();

	        // Click  Poll 
	        WebElement excellent = driver.findElement(By.id("pollanswers-1"));
	        WebElement good = driver.findElement(By.id("pollanswers-2"));
	        WebElement poor = driver.findElement(By.id("pollanswers-3"));
	        WebElement veryBad = driver.findElement(By.id("pollanswers-4"));

	        excellent.click();
	        s1.assertTrue(excellent.isSelected());

	        good.click();
	        s1.assertTrue(good.isSelected());

	        poor.click();
	        s1.assertTrue(poor.isSelected());

	        veryBad.click();
	        s1.assertTrue(veryBad.isSelected());

	        // Hard Assert
	        Assert.assertTrue(veryBad.isSelected());

	     
	        driver.findElement(By.linkText("Log out")).click();
	        driver.close();

	        s1.assertAll();
	    }
	}