package com.crm.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OrangeHRMDDT	 {

    WebDriver driver;

    @DataProvider(name = "orangeLogin")
    public Object[][] sender() throws IOException {

        Properties prop = new Properties();

        FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\ConfigHRM.properties");

        prop.load(fis);

        Object[][] obj = new Object[1][2];

        obj[0][0] = prop.getProperty("username");
        obj[0][1] = prop.getProperty("password");


        return obj;
    }

    @Test(dataProvider = "orangeLogin")
    public void receiver(String username, String password) throws Exception {

        Properties prop = new Properties();

        FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\ConfigHRM.properties");

        prop.load(fis);

        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");

        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(3000);

        driver.quit();
    }
}