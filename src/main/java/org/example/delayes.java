package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class delayes {
    WebDriver driver;
    WebElement startbutton;
    @BeforeClass
    public void init_driver(){
        driver=new FirefoxDriver();
        driver.get("https://practice-automation.com/javascript-delays/");

    }
    @Test
    public void test_delayes(){
        startbutton=driver.findElement(By.id("start"));
        startbutton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement the_elment=driver.findElement(By.xpath("//div[@id='delay']"));
By elm_by=By.xpath("//div[@id='delay']");
        Boolean element = wait.until(ExpectedConditions.textToBe(elm_by,"Liftoff!"));
        WebElement the_text=driver.findElement(By.xpath("//div[@id='delay']"));
        System.out.println( the_text.getText());

    }
 @AfterClass
 public void close_driver(){
        driver.close();
 }
}
