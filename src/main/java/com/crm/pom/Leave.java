package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//a[text()='Apply']")
    private WebElement applyLeave;

    @FindBy(xpath = "//a[text()='Leave List']")
    private WebElement leaveList;

    @FindBy(xpath = "//span[text()='Entitlements ']")
    private WebElement entitlements;

    @FindBy(xpath = "//span[text()='Reports ']")
    private WebElement reports;

    @FindBy(xpath = "//span[text()='Configure ']")
    private WebElement configure;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement leaveType;

    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
    private WebElement fromDate;

    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
    private WebElement toDate;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement applyButton;


    public Leave(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement leaveMenu() {
        return leaveMenu;
    }

    public WebElement applyLeaveOption() {
        return applyLeave;
    }

    public WebElement leaveListOption() {
        return leaveList;
    }

    public WebElement entitlementsOption() {
        return entitlements;
    }

    public WebElement reportsOption() {
        return reports;
    }

    public WebElement configureOption() {
        return configure;
    }

    public WebElement leaveTypeDropdown() {
        return leaveType;
    }

    public WebElement fromDateField() {
        return fromDate;
    }

    public WebElement toDateField() {
        return toDate;
    }

    public WebElement applyButton() {
        return applyButton;
    }


}