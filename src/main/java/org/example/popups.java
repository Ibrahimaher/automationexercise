package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

public class popups {
  WebDriver driver;
  WebElement alert;
  WebElement confirm;
  WebElement promot;
  @BeforeClass
   public void init_driver(){
      driver=new FirefoxDriver();
      driver.get("https://practice-automation.com/popups/");
  }
  @AfterMethod
  public void backtopage(){

  }
@Test(priority = 1)
public void testpopups1(){
      alert=driver.findElement(By.id("alert"));
      alert.click();
    Alert alert = driver.switchTo().alert();
    String alertMessage = alert.getText();
    System.out.println(alertMessage);
    alert.accept();
}
@Test(priority = 2)
public void testpopups2(){
confirm=driver.findElement(By.id("confirm"));
confirm.click();
    Alert alert = driver.switchTo().alert();
    String alertMessage = alert.getText();
    System.out.println(alertMessage);
    alert.accept();
}
@Test(priority = 3)
public void testpopups3(){
      promot=driver.findElement(By.id("prompt"));
      promot.click();
    Alert alert = driver.switchTo().alert();
    String alertMessage = alert.getText();
    System.out.println(alertMessage);
    alert.accept();
}

@AfterClass
public void closedriver() {
    driver.close();
}
}
