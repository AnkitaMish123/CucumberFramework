package com.vtiger.stepdefinitions;

import com.vtiger.pages.HomePage;
import com.vtiger.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class loginsteps extends basesteps {

    public WebDriver driver;
public   LoginPage lp;
public  HomePage hp;

@Before
public void getScenarioName(Scenario scenario)
{
  TCName = scenario.getName();
}

@After
public  void tierdown()
{
    if(driver!=null)
        driver.quit();
}
    @Given("user is in login page")
    public void user_is_in_login_page() {
        initiation();
         lp = new LoginPage(driver);
         hp = new HomePage(driver);

    }

  //  @When("user enter valid credentials and click on login button")
    //public void user_enter_valid_credentials_and_click_on_login_button(String uname, String pwd) {

      //  lp.login(dt.get(TCName).get("Userid"), dt.get(TCName).get("Password"));
    //}


    @When("user enter valid credentials userid  and password and  hit login button")
    public void user_enter_valid_credentials_userid_and_password_and_hit_login_button() {
        lp.login(dt.get(TCName).get("Userid"), dt.get(TCName).get("Password"));
    }
        //  @When("user enter valid credentials userid as {string} and password as {string} and  hit login button")
    //public void user_enter_valid_credentials_userid_as_and_password_as_and_hit_login_button(String uname, String pwd) {

      //  lp.login(dt.get(TCName).get("Userid"), dt.get(TCName).get("Password"));
    //}


    @Then("user should navigated to home page")
    public void user_should_navigated_to_home_page() {
        
        hp.verifyHome();
    }
    @Then("user should be able to logout button on home page")
    public void user_should_be_able_to_logout_button_on_home_page() {
       // driver.findElement(By.xpath("//a[href= '/html/body/table[1]/tbody/tr[1]']")).click();
        hp.verifyLogout();
    }



}
