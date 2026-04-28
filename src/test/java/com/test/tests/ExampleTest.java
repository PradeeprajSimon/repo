package com.test.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.test.pages.LoginPage;

public class ExampleTest {

    @Test
    public void loginTest() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

       driver.get("file:///D:/sta_test/demo/index.html");

        LoginPage page = new LoginPage(driver);

        page.enterUsername("admin");
        page.enterPassword("1234");
        page.clickLogin();

        Thread.sleep(2000);

        String result = page.getResult();

        System.out.println(result);

        assert result.equals("Login Success");

        driver.quit();
    }
}