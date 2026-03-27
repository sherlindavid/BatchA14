package Task;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Task6  extends BaseClass {
	  @Test
	    public void socialMediaTest() throws InterruptedException {

	        // Scroll down
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollBy(0,600)");

	     
	        List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

	        for(WebElement link : links){
	            link.click();
	        }

	        
	        String parent = driver.getWindowHandle();
	        Set<String> allWindows = driver.getWindowHandles();

	        for(String win : allWindows)
	        {
	            if(!win.equals(parent))
	            {
	                driver.switchTo().window(win);

	                String url = driver.getCurrentUrl();

	                // Facebook create account
	                if(url.contains("facebook")){
	                    System.out.println("Facebook opened");
	                }

	                // Twitter create account
	                if(url.contains("twitter")){
	                    System.out.println("Twitter opened");
	                }

	                // Close child window
	                driver.close();
	            }
	        }
	        // Switch back to parent window
	        driver.switchTo().window(parent);
	    }
}