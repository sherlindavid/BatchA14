package com.crm.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PIM {

    WebDriver driver;

    public PIM(WebDriver driver) {
        this.driver = driver;
    }

    // TC-82 PIM menu
    public WebElement pimMenu() {
        return driver.findElement(By.xpath("//span[text()='PIM']"));
    }

    // TC-83 Employee List header
    public WebElement employeeListHeader() {
        return driver.findElement(By.xpath("//h5[text()='Employee Information']"));
    }

    // TC-84 Add Employee button
    public WebElement addEmployeeButton() {
        return driver.findElement(By.xpath("//button[text()=' Add ']"));
    }

    // TC-85 First Name field
    public WebElement firstNameField() {
        return driver.findElement(By.name("firstName"));
    }

    // TC-86 Last Name field
    public WebElement lastNameField() {
        return driver.findElement(By.name("lastName"));
    }

    // TC-87 Employee ID field
    public WebElement employeeIdField() {
        return driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
    }

    // TC-88 Save button
    public WebElement saveButton() {
        return driver.findElement(By.xpath("//button[@type='submit']"));
    }

    // TC-89 Cancel button
    public WebElement cancelButton() {
        return driver.findElement(By.xpath("//button[text()=' Cancel ']"));
    }

    // TC-90 Search employee field
    public WebElement employeeSearchField() {
        return driver.findElement(By.xpath("(//input[@placeholder='Type for hints...'])[1]"));
    }

    // TC-91 Reset button
    public WebElement resetButton() {
        return driver.findElement(By.xpath("//button[text()=' Reset ']"));
    }

    // TC-92 Edit icon
    public WebElement editIcon() {
        return driver.findElement(By.xpath("(//button[@type='button'])[6]"));
    }

    // TC-93 Delete icon
    public WebElement deleteIcon() {
        return driver.findElement(By.xpath("(//button[@type='button'])[5]"));
    }
}