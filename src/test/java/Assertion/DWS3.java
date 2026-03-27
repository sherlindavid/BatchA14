package Assertion;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class DWS3 {
	    @Test
	    public void testGiftCard() {

	        WebDriver driver = new ChromeDriver();
	        SoftAssert soft = new SoftAssert();

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.manage().window().maximize();

	     
	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("sherlin@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("Sherlin@123");
	        driver.findElement(By.cssSelector("input.login-button")).click();

	     
	        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

	        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("priya");
	        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("priya@gmail.com");

	        driver.findElement(By.id("add-to-cart-button-2")).click();

	        driver.findElement(By.linkText("Shopping cart")).click();

	        // Verify
	        soft.assertTrue(driver.getPageSource().contains("$25 Virtual Gift Card"));

	        // Remove
	        driver.findElement(By.name("removefromcart")).click();
	        driver.findElement(By.name("updatecart")).click();

	        Assert.assertTrue(true);

	        driver.findElement(By.linkText("Log out")).click();
	        driver.close();

	        soft.assertAll();
	    }
	}