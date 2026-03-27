package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;
import com.crm.pom.Leave;

public class LeaveModule {

    @Test
    public void m1() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

     
        Login log = new Login(driver);
        log.username().sendKeys("Admin");
        log.password().sendKeys("admin123");
        log.loginbutton().click();

      
        Leave leave = new Leave(driver);

        leave.leaveMenu().click();

       
        System.out.println(leave.applyLeaveOption().isDisplayed());
        System.out.println(leave.leaveListOption().isDisplayed());
        System.out.println(leave.entitlementsOption().isDisplayed());
        System.out.println(leave.reportsOption().isDisplayed());
        System.out.println(leave.configureOption().isDisplayed());

        // Apply Leave
        leave.applyLeaveOption().click();

        //  form fields
        System.out.println(leave.leaveTypeDropdown().isDisplayed());
        System.out.println(leave.fromDateField().isDisplayed());
        System.out.println(leave.toDateField().isDisplayed());
        System.out.println(leave.applyButton().isDisplayed());


        driver.quit();
    }
}