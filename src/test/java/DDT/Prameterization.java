package DDT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Prameterization {

	public static WebDriver driver;
	@Parameters({"browser","url","username","password"})
	@Test
	public void main1(String browser, String url, String username, String password) throws InterruptedException {
//		String browser = "chrome";
		
		 if(browser.equals(browser)) {
			 driver= new ChromeDriver();
			 
		 }
		 else if(browser.equals("edge")) {
			 driver= new EdgeDriver();
			 
		 }
		 else if(browser.equals("firefox")) {
			 driver= new FirefoxDriver(); 
		 }
		 else {
			 driver = new ChromeDriver();
		 }
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	       driver.get(url);
	       driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys(username);
			driver.findElement(By.name("Password")).sendKeys(password);
			driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
	        
	
	}

}
