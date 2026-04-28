package com.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String u) {
        driver.findElement(By.id("username")).sendKeys(u);
    }

    public void enterPassword(String p) {
        driver.findElement(By.id("password")).sendKeys(p);
    }

    public void clickLogin() {
        driver.findElement(By.id("loginBtn")).click();
    }

    public String getResult() {
        return driver.findElement(By.id("result")).getText();
    }
}