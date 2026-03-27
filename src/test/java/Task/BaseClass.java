package Task;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	 WebDriver driver = new ChromeDriver();

	    @BeforeMethod
	    public void preCondition() {

	       
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();

	       
	        driver.get("https://demowebshop.tricentis.com/");

	       
	        String url = driver.getCurrentUrl();
	        System.out.println(url);

	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("123456");
	        driver.findElement(By.xpath("//input[@value='Log in']")).click();
	    }

	    @AfterMethod
	    public void postCondition() {

	       
	        driver.findElement(By.linkText("Log out")).click();

	        
	        driver.close();
	    }
}