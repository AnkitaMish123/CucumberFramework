package com.vtiger.pages;

import com.vtiger.Utilities.UiActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class LoginPage extends UiActions {


    //private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@name = 'user_name']")
    WebElement tb_username;

    @FindBy(xpath = "//input[@name = 'user_password']")
    WebElement tb_password;

    @FindBy(name ="Login")
    WebElement btn_login;

    // @FindBy(xpath="")
    // List<WebElement> ids;

    public void login(String uid, String pwd) {

        SetUserID(uid);
        SetPassword(pwd);
        Loginbtn();
    }


    public void SetUserID(String uid) {

        SetupUID(tb_username, uid);
    }

    public void SetPassword(String pwd) {
        SetUpPassword(tb_password, pwd);
    }

    public void Loginbtn(){
        ClickElement(btn_login);
    }

}
