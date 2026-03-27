package Task;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
public class Task5 extends BaseClass {
	@Test
    public void twitterTest() throws InterruptedException {

        // Scroll down
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,600)");

        // Find all social media links
        List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

        // Click all links
        for(WebElement link : links){
            link.click();
            Thread.sleep(2000);
            driver.navigate().back();
        }

        // Open Twitter
        driver.findElement(By.linkText("Twitter")).click();

        // Click create account
        System.out.println("Twitter page opened - Create account");

     
    }
}