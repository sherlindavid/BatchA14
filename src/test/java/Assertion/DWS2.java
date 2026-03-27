package Assertion;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.time.Duration;
public class DWS2 {
	 @Test
	    public void testDownloadCart() {

	        WebDriver driver = new ChromeDriver();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        SoftAssert soft = new SoftAssert();

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.manage().window().maximize();

	      
	        driver.findElement(By.linkText("Log in")).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));

	        driver.findElement(By.id("Email")).sendKeys("sherlin@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("Sherlin@123");
	        driver.findElement(By.cssSelector("input.login-button")).click();

	       
	        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Digital downloads"))).click();

	        // Add 
	        int addCount = driver.findElements(By.cssSelector("input[value='Add to cart']")).size();
	        for (int i = 0; i < addCount; i++) {
	            driver.findElements(By.cssSelector("input[value='Add to cart']")).get(i).click();
	        }

	        driver.findElement(By.linkText("Shopping cart")).click();

	        int count = driver.findElements(By.className("product-unit-price")).size();

	        double max = 0;
	        int index = 0;
	        String removedProduct = "";

	        for (int i = 0; i < count; i++) {

	            String priceText = driver.findElements(By.className("product-unit-price")).get(i).getText();

	            double price = Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));

	            if (price > max) {
	                max = price;
	                index = i;

	                removedProduct = driver.findElements(By.className("product-name")).get(i).getText();
	            }
	        }

	        // Remove 
	        driver.findElements(By.name("removefromcart")).get(index).click();
	        driver.findElement(By.name("updatecart")).click();

	     
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("order-summary-content")));

	  
	        String pageText = driver.getPageSource();

	        soft.assertFalse(pageText.contains(removedProduct), "Product not removed");
	        Assert.assertFalse(pageText.contains(removedProduct));

	     
	        driver.findElement(By.linkText("Log out")).click();
	        driver.close();

	        soft.assertAll();
	    }
}