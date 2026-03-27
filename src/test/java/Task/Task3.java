package Task;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Task3   extends BaseClass {
	   @Test
	    public void digitalDownloadTest() throws InterruptedException {

	        
	        driver.findElement(By.linkText("Digital downloads")).click();

	       
	        List<WebElement> add =  driver.findElements(By.xpath("//input[@value='Add to cart']"));

	        for(WebElement a : add)
	        {
	            a.click();
	        }

	       
	        driver.findElement(By.linkText("Shopping cart")).click();

	     
	        List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

	        double max = 0;
	        int index = 0;

	        for(int i=0;i<prices.size();i++)
	        {
	            String p = prices.get(i).getText().replace("$","");
	            double price = Double.parseDouble(p);

	            if(price > max)
	            {
	                max = price;
	                index = i;
	            }
	        }

	        
	        List<WebElement> remove = driver.findElements(By.name("removefromcart"));

	        remove.get(index).click();

	        driver.findElement(By.name("updatecart")).click();

	        System.out.println("Highest price product removed");
	    }

}