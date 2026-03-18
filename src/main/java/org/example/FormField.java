package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
public class FormField {
    WebElement name;
    WebElement password;
    WebElement drink;
    WebElement color;
    WebElement menue;
    WebElement email;
    WebElement message;
    WebElement submit;
    WebDriver driver;

  @BeforeClass
  public void init_driver(){
      driver=new FirefoxDriver();
      driver.get("https://practice-automation.com/form-fields/");
  }
@Test
public void filling_form(){
      name=driver.findElement(By.id("name-input"));
      name.sendKeys("hima");
      password=driver.findElement(By.cssSelector("input[type='password']"));
      password.sendKeys("leo12345678");
      drink=driver.findElement(By.id("drink1"));
      drink.click();
      color=driver.findElement(By.id("color1"));
      color.click();
      menue=driver.findElement(By.id("automation"));
    Select select=new Select(menue);
    select.selectByIndex(2);
    email=driver.findElement(By.id("email"));
    email.sendKeys("itaher@gmail.com");
    message=driver.findElement(By.id("message"));
    message.sendKeys("noononononon");
    submit=driver.findElement(By.id("submit-btn"));
    submit.click();
    Alert alert = driver.switchTo().alert();
    String alertMessage = alert.getText();
    System.out.println(alertMessage);

}
@AfterClass
 public void closedriver(){
      driver.close();
}
}
