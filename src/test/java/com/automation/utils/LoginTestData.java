package com.automation.utils;
public class LoginTestData {
  private final String username,password,expectedResult;
  public LoginTestData(String username,String password,String expectedResult){this.username=username;this.password=password;this.expectedResult=expectedResult;}
  public String getUsername(){return username;} public String getPassword(){return password;} public String getExpectedResult(){return expectedResult;}
}
