package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TestNG {
WebDriver driver;
    WebElement username;
    WebElement password;
    WebElement login_button;
    WebElement Error_message;
    SoftAssert soft=new SoftAssert();


    @BeforeClass
public void Bclass(){
     driver=new ChromeDriver();
}
@BeforeMethod
public void b_method(){
    driver.get("https://the-internet.herokuapp.com/login");
    username=driver.findElement(By.id("username"));
    password=driver.findElement(By.id("password"));
    login_button=driver.findElement(By.cssSelector("button[class$='radius']"));

}
@Test(priority = 0)
public void Valid_login(){

 username.sendKeys("tomsmith");
 password.sendKeys("SuperSecretPassword!");
 login_button.click();
 String expected_url="https://the-internet.herokuapp.com/secure";
 String actul_url=driver.getCurrentUrl();
 Assert.assertEquals(expected_url,actul_url);
WebElement login_meesage_elment = driver.findElement(By.id("flash"));

   String actul_color= login_meesage_elment.getCssValue("background-color");
   String expected_color="rgba(93, 164, 35, 1)";
   String actul= Color.fromString(actul_color).asHex();
   String expeced="#5da423";
   soft.assertEquals(actul,expeced);
    soft.assertEquals(actul_color,"cccc");

   soft.assertEquals(actul_color,expected_color);
String login_m_text=login_meesage_elment.getText();
    System.out.println(login_m_text);
String expected_messsage="You logged into a secure area!\n" +
        "×";
Assert.assertEquals(login_m_text,expected_messsage);

WebElement logout=driver.findElement(By.cssSelector("a[class$='button secondary radius']"));
Assert.assertTrue(logout.isDisplayed());
soft.assertAll();
}
@Test(priority = 1)
public void invalid_login_invalid_username(){
    username.sendKeys("hima ");
    password.sendKeys("SuperSecretPassword!");
    login_button.click();
   /* WebElement erorr_elment=driver.findElement(By.id("flash"));
    String error_message=erorr_elment.getText();
    System.out.println(error_message);
    String expected_erorr_message="Your username is invalid!\n" +
            "×";
    Assert.assertEquals(error_message,expected_erorr_message);*/



}
@Test(priority = 2)
    public void invalid_login_invalid_password(){

        username.sendKeys("tomsmith");
        password.sendKeys("Leohima111");
        login_button.click();
   // WebElement erorr_elment=driver.findElement(By.id("flash"));
   /* String error_message=erorr_elment.getText();
    System.out.println(error_message);
    String expected_erorr_message="Your username is invalid!\n" +
            "×";
    Assert.assertEquals(error_message,expected_erorr_message);*/
    }
    @Test(priority = 3)
    public void invalid_login_empty_data(){

        username.sendKeys("");
        password.sendKeys("");
        login_button.click();
        //WebElement erorr_elment=driver.findElement(By.id("flash"));
        /*String error_message=erorr_elment.getText();
        System.out.println(error_message);
        String expected_erorr_message="Your username is invalid!\n" +
                "×";
        Assert.assertEquals(error_message,expected_erorr_message);*/
    }
    @Test(priority = 3)
    public void invalid_login_long_data(){

        username.sendKeys("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        password.sendKeys("fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff");
        login_button.click();
        /*WebElement erorr_elment=driver.findElement(By.id("flash"));
        String error_message=erorr_elment.getText();
        System.out.println(error_message);
        String expected_erorr_message="Your username is invalid!\n" +
                "×";
        Assert.assertEquals(error_message,expected_erorr_message);*/
    }

 @AfterClass
 public void after_class(){
driver.close();
 }
}
