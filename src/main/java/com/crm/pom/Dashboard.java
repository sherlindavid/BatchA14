package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement profileMenu;

    @FindBy(linkText = "Logout")
    private WebElement logoutButton;

    @FindBy(xpath = "//p[text()='Assign Leave']")
    private WebElement assignLeave;

    @FindBy(xpath = "//p[text()='Leave List']")
    private WebElement leaveList;

    @FindBy(xpath = "//p[text()='Timesheets']")
    private WebElement timesheets;

    @FindBy(xpath = "//p[text()='Apply Leave']")
    private WebElement applyLeave;

    @FindBy(xpath = "//p[text()='My Leave']")
    private WebElement myLeave;

    @FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
    private WebElement userProfileName;

    @FindBy(xpath = "//p[text()='Time at Work']")
    private WebElement timeAtWorkWidget;

    @FindBy(xpath = "//p[text()='My Actions']")
    private WebElement myActionsWidget;

    @FindBy(xpath = "//p[text()='Quick Launch']")
    private WebElement quickLaunchSection;

    @FindBy(xpath = "//p[text()='Buzz Latest Posts']")
    private WebElement buzzSection;

    public Dashboard(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement dashboardHeader() {
        return dashboardHeader;
    }

    public WebElement profileMenu() {
        return profileMenu;
    }

    public WebElement logoutButton() {
        return logoutButton;
    }

    public WebElement assignLeave() {
        return assignLeave;
    }

    public WebElement leaveList() {
        return leaveList;
    }

    public WebElement timesheets() {
        return timesheets;
    }

    public WebElement applyLeave() {
        return applyLeave;
    }

    public WebElement myLeave() {
        return myLeave;
    }

    public WebElement userProfileName() {
        return userProfileName;
    }

    public WebElement timeAtWorkWidget() {
        return timeAtWorkWidget;
    }

    public WebElement myActionsWidget() {
        return myActionsWidget;
    }

    public WebElement quickLaunchSection() {
        return quickLaunchSection;
    }

    public WebElement buzzSection() {
        return buzzSection;
    }

    public void logoutAction() {
        profileMenu.click();
        logoutButton.click();
    }
}