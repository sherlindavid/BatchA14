package Task;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Task4 extends BaseClass{
	@Test
    public void dropdownTest() {

        
        driver.findElement(By.linkText("Digital downloads")).click();

   
        Select sort = new Select(driver.findElement(By.id("products-orderby")));
        List<WebElement> sortOptions = sort.getOptions();

        for(WebElement s : sortOptions){
            System.out.println(s.getText());
        }

      
        Select view = new Select(driver.findElement(By.id("products-viewmode")));
        List<WebElement> viewOptions = view.getOptions();

        for(WebElement v : viewOptions){
            System.out.println(v.getText());
        }

        
        Select display = new Select(driver.findElement(By.id("products-pagesize")));
        List<WebElement> displayOptions = display.getOptions();

        for(WebElement d : displayOptions){
            System.out.println(d.getText());
        }
    }
}