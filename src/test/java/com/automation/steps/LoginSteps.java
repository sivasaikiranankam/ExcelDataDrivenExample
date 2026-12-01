package com.automation.steps;
import com.automation.hooks.Hooks;
import com.automation.pages.LoginPage;
import com.automation.utils.ExcelReader;
import com.automation.utils.LoginTestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
public class LoginSteps {
  private LoginPage page; private LoginTestData data; private boolean success; private String error;
  @Given("I open the SauceDemo login page") public void openLoginPage(){page=new LoginPage(Hooks.driver);page.open();}
  @When("I login using Excel row {int}") public void loginUsingExcel(Integer row){
    data=ExcelReader.getLoginData(row); page.login(data.getUsername(),data.getPassword()); success=page.isLoginSuccessful();
    if(!success) error=page.getErrorMessage();
  }
  @Then("the login result should be {string}") public void verifyResult(String expected){
    if(expected.equalsIgnoreCase("Success")) Assert.assertTrue(success,"Expected login success but it failed.");
    else if(expected.equalsIgnoreCase("Failure")){Assert.assertFalse(success,"Expected login failure but it succeeded.");Assert.assertTrue(error!=null&&!error.isBlank(),"Expected error message was not displayed.");}
    else Assert.fail("Unsupported expected result: "+expected);
  }
}
