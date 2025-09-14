package com.vtiger.pages;

import com.vtiger.Utilities.UiActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends UiActions {

    public  HomePage(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Home")
    WebElement lnk_Home;

    @FindBy(linkText = "Logout")
    WebElement lnk_logout;

    public void verifyHome()
    {
        lnk_Home.isDisplayed();
    }

    public void verifyLogout()
    {
        lnk_logout.isDisplayed();
    }

    public  void clickLogout()
    {
        lnk_logout.click();
    }
}
