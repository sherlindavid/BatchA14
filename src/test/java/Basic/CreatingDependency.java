package Basic;
//import static org.testng.Assert.fail;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class CreatingDependency {
	@Test()
	public void createAccount() { 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.mumbaiindians.com/");
		driver.close();	
//		fail("Account is not created....");
	}	
	@Test(dependsOnMethods = "createAccount")
	public void updateAccount() { 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.royalchallengers.com/");
		driver.close();		
	}
//	@Test( dependsOnMethods = {"updateAccount"})
	@Test( dependsOnMethods = {"createAccount","updateAccount"})
	public void deleteAccount() { 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
	}		
}