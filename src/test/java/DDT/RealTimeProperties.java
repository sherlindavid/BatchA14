package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class RealTimeProperties {
	
	public static WebDriver driver;
	
	@Test
	public void login() throws IOException, InterruptedException {
		
	Properties prop = new Properties();
		
//		step 2 :create stream
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
		
//		step 3: load inside properties
		prop.load(fis);
		
//		step 4 : read data
		String browser = prop.getProperty("browser");
		System.out.println(browser);
		
		String url = prop.getProperty("url");
		System.out.println(url);
		
		String username = prop.getProperty("username");
		System.out.println(username);
		
		String password = prop.getProperty("password");
		System.out.println(password);
		
		
		 if(browser.equalsIgnoreCase("chrome")) {
			 driver= new ChromeDriver();
			 
		 }
		 else if(browser.equalsIgnoreCase("edge")) {
			 driver= new EdgeDriver();
			 
		 }
		 else if(browser.equalsIgnoreCase("firefox")) {
			 driver= new FirefoxDriver(); 
		 }
		 else {
			 driver= new ChromeDriver();
		 }
		 
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get(url);

	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys(username);
	        driver.findElement(By.id("Password")).sendKeys(password);
	        driver.findElement(By.xpath("//input[@value='Log in']")).click();
	        Thread.sleep(2000);
	        driver.close();
	
	}

}
