package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;
import com.crm.pom.Admin;

public class AdminModule {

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

        Admin ad = new Admin(driver);

        ad.adminMenu().click();

        System.out.println(ad.addButton().isDisplayed());
        System.out.println(ad.usernameField().isDisplayed());
        System.out.println(ad.searchButton().isDisplayed());
        System.out.println(ad.editIcon().isDisplayed());

        driver.quit();
    }
}