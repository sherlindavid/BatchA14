package TestNgFeatures;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

public class TestCase1 extends DwsLogin {
@Test
public void tc_001() {
	driver.findElement(By.xpath("//a[contains (text(),'Digital downloads')]")).click();
   }

}