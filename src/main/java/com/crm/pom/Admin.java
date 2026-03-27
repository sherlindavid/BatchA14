package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//span[text()='User Management ']")
    private WebElement userManagement;

    @FindBy(xpath = "//button[text()=' Add ']")
    private WebElement addButton;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeNameField;

    @FindBy(xpath = "(//input[@type='password'])[1]")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[text()=' Reset ']")
    private WebElement resetButton;

    @FindBy(xpath = "(//button[@type='button'])[6]")
    private WebElement deleteIcon;

    @FindBy(xpath = "(//button[@type='button'])[5]")
    private WebElement editIcon;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[text()=' Cancel ']")
    private WebElement cancelButton;

    @FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[1]")
    private WebElement userRoleDropdown;

    @FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[2]")
    private WebElement statusDropdown;

    public Admin(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement adminMenu() {
        return adminMenu;
    }

    public WebElement userManagement() {
        return userManagement;
    }

    public WebElement addButton() {
        return addButton;
    }

    public WebElement usernameField() {
        return usernameField;
    }

    public WebElement employeeNameField() {
        return employeeNameField;
    }

    public WebElement passwordField() {
        return passwordField;
    }

    public WebElement searchButton() {
        return searchButton;
    }

    public WebElement resetButton() {
        return resetButton;
    }

    public WebElement deleteIcon() {
        return deleteIcon;
    }

    public WebElement editIcon() {
        return editIcon;
    }

    public WebElement saveButton() {
        return saveButton;
    }

    public WebElement cancelButton() {
        return cancelButton;
    }

    public WebElement userRoleDropdown() {
        return userRoleDropdown;
    }

    public WebElement statusDropdown() {
        return statusDropdown;
    }
}