package com.crm.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class OrangehrmConfigA {

    public static WebDriver driver = null;

    @BeforeClass
    public static void preCondition() throws InterruptedException {

        String browser = "chrome";

        if(browser.equals("chrome")) {
            driver = new ChromeDriver();
        }
        else if(browser.equals("edge")) {
            driver = new EdgeDriver();
        }
        else if(browser.equals("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        Thread.sleep(2000);

        driver.get("url");
    }

    @BeforeMethod
    public static void login() {

        driver.findElement(By.name("username")).sendKeys("username");

        driver.findElement(By.name("password")).sendKeys("password");

        driver.findElement(By.xpath("login-button")).click();
    }

    @AfterMethod
    public static void logout() throws InterruptedException {

        Thread.sleep(2000);

        driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();

        driver.findElement(By.linkText("Logout")).click();
    }

    @AfterClass
    public static void postCondition() {
        driver.close();
    }
}