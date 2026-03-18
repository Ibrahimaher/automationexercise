package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

public class Login_page extends Base_bage{

    WebElement logout_btn;
    By logout_btn_by=By.cssSelector("a[href='/logout']");
    WebElement email;
    By email_by=By.cssSelector("input[data-qa='login-email']");
    WebElement password;
    By password_by=By.cssSelector("input[placeholder='Password']");
    WebElement login_btn;
    By login_btn_by=By.cssSelector("button[data-qa='login-button']");
    WebElement login_message;
    By login_message_by=By.cssSelector("div[class='item active'] h1:nth-child(1)");
    SoftAssert soft=new SoftAssert();

    public Login_page(WebDriver driver) {
        super(driver);
    }

    public void logout_login(){
        logout_btn=driver.findElement(logout_btn_by);
        logout_btn.click();
        email=driver.findElement(email_by);
        email.sendKeys("itaher796@gmail.com");
        password=driver.findElement(password_by);
        password.sendKeys("ibrahim123456");
        login_btn=driver.findElement(login_btn_by);
        login_btn.click();
        login_message=driver.findElement(login_message_by);
        String actul_message=login_message.getText();
        System.out.println(actul_message);
        String expected_message="AutomationExercise";
        soft.assertEquals(expected_message,actul_message);
        soft.assertAll();
    }
}
