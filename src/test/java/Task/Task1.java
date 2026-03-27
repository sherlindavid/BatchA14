package Task;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
public class Task1 extends BaseClass{
	 @Test
	    public void giftCardTest() throws InterruptedException {

	        
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollBy(0,500)");

	       
	        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

	      
	        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("sherlin");
	        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("sherlin@gmail.com");
	        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Admin");
	        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("admin@gmail.com");

	     
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

	        
	        driver.findElement(By.id("add-to-cart-button-2")).click();

	        
	        driver.findElement(By.linkText("Shopping cart")).click();

	        
	        System.out.println("Gift card added successfully");
	    }
}