package Task;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
public class Task2 extends BaseClass {

    @Test
    public void socialMediaTest() throws InterruptedException {

       
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,600)");

        
        List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

        
        for(WebElement link : links){
            link.click();
            Thread.sleep(2000);
            driver.navigate().back();
        }

       
        driver.findElement(By.linkText("Facebook")).click();

      
        driver.findElement(By.linkText("Create new account")).click();

       
        driver.findElement(By.name("firstname")).sendKeys("sherlin");
        driver.findElement(By.name("lastname")).sendKeys("david");
        driver.findElement(By.name("reg_email__")).sendKeys("sherlin@gmail.com");
        driver.findElement(By.name("reg_passwd__")).sendKeys("123456");
    }

}