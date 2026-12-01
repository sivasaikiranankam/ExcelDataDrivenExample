package com.automation.utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class DriverFactory {
  private DriverFactory(){}
  public static WebDriver createDriver(){
    ChromeOptions options=new ChromeOptions();
    if(Boolean.parseBoolean(System.getProperty("headless","false"))) options.addArguments("--headless=new");
    options.addArguments("--window-size=1440,1000","--disable-dev-shm-usage","--no-sandbox");
    return new ChromeDriver(options); // Selenium Manager resolves ChromeDriver.
  }
}
