package com.test.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.test.pages.LoginPage;

public class ExampleTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"admin", "1234", "Login Success"},
            {"user", "wrong", "Login Failed"},
            {"test", "1111", "Login Failed"}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, String expected) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("file:///D:/sta_test/selenium-demo/demo/index.html");

        LoginPage page = new LoginPage(driver);

        page.login(username, password);

        Thread.sleep(2000);

        String actual = page.getResult();

        System.out.println("User: " + username + " → " + actual);

        Assert.assertEquals(actual, expected);

        driver.quit();
    }
}