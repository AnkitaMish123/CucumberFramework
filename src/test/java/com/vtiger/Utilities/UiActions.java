package com.vtiger.Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UiActions {

    WebDriver driver;
    WebDriverWait wait;
    public UiActions(WebDriver driver){

        this.driver= driver;
        PageFactory.initElements(driver, this);

    }

    public void SetupUID(WebElement ele, String UID){
        try{
            //wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(ele));
            ele.clear();
            ele.sendKeys(UID);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public  void SetUpPassword(WebElement ele, String pwd)
    {
        try{
            wait.until(ExpectedConditions.visibilityOf(ele));
            ele.clear();
            ele.sendKeys(pwd);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ClickElement(WebElement ele)
    {
        try{
            wait.until(ExpectedConditions.elementToBeClickable(ele));
            ele.click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public  void IsExists(WebElement ele)

    {

        try
        {
            wait.until(ExpectedConditions.visibilityOf(ele));
            ele.isDisplayed();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
