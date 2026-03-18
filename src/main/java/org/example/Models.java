package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Models {
    WebDriver driver;
    WebElement model_button;
    WebElement name;
    WebElement email;
    WebElement message;
    WebElement submit_button;
    @BeforeClass
    public void init_driver(){
        driver=new FirefoxDriver();
        driver.get("https://practice-automation.com/modals/");
    }
    @Test
    public void test_model() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        model_button=driver.findElement(By.id("formModal"));
        model_button.click();
        name= driver.findElement(By.id("g1051-name"));
        name.sendKeys("ibrahim");
        email=driver.findElement(By.id("g1051-email"));
        email.sendKeys("itaher811@gmail.com");
        message=driver.findElement(By.id("contact-form-comment-g1051-message"));
        message.sendKeys("we love ibrahim");
        submit_button=driver.findElement(By.className("pushbutton-wide"));
        submit_button.click();
    }
    @AfterClass
    public void closedriver(){
        driver.close();
    }
}
