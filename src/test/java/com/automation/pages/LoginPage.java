package com.automation.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class LoginPage {
  private final WebDriver driver; private final WebDriverWait wait;
  private final By username=By.id("user-name"), password=By.id("password"), login=By.id("login-button"), error=By.cssSelector("[data-test='error']");
  public LoginPage(WebDriver driver){this.driver=driver;wait=new WebDriverWait(driver,Duration.ofSeconds(15));}
  public void open(){driver.get("https://www.saucedemo.com/");wait.until(ExpectedConditions.visibilityOfElementLocated(username));}
  public void login(String user,String pass){
    wait.until(ExpectedConditions.visibilityOfElementLocated(username)).clear(); driver.findElement(username).sendKeys(user);
    driver.findElement(password).clear(); driver.findElement(password).sendKeys(pass); driver.findElement(login).click();
  }
  public boolean isLoginSuccessful(){try{wait.until(ExpectedConditions.urlContains("inventory.html"));return true;}catch(Exception e){return false;}}
  public String getErrorMessage(){return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText();}
}
