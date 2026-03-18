package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Slider {
    WebDriver driver;
    WebElement slide;
    @BeforeClass
    public void init_driver(){
        driver=new FirefoxDriver();
        driver.get("https://practice-automation.com/slider/");
    }
   @Test
   public void testslider(){
        slide=driver.findElement(By.id("slideMe"));
       Actions move = new Actions(driver);
       move.dragAndDropBy(slide, 50, 0).build().perform();
   }
 @AfterClass
 public void closedriver(){
        driver.close();
 }
}
