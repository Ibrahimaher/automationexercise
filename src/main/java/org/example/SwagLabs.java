package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SwagLabs {
  WebDriver driver;
 @BeforeClass
 public void before_class(){
     driver=new FirefoxDriver();
     driver.manage().window().maximize();
 }
@Test(priority = 0)
public void login(){
    driver.get("https://www.saucedemo.com/");
    WebElement username=driver.findElement(By.id("user-name"));
    WebElement password=driver.findElement(By.id("password"));
    WebElement login_button=driver.findElement(By.id("login-button"));
    username.sendKeys("standard_user");
    password.sendKeys("secret_sauce");
    login_button.click();
    String actule_url=driver.getCurrentUrl();
    String expexted_url="https://www.saucedemo.com/inventory.html";
    Assert.assertEquals(actule_url,expexted_url);
}
@Test(priority = 1)
 public void filter() throws InterruptedException {
     WebElement menu=driver.findElement(By.cssSelector("select[class='product_sort_container']"));
    menu.click();
    Select select=new Select(menu);
    select.selectByIndex(1);
}
@Test(priority = 2)
public void addTocart() throws InterruptedException {
    WebElement addToCart=driver.findElement(By.id("add-to-cart-sauce-labs-onesie"));
    addToCart.click();
    Thread.sleep(1000);
}
@Test(priority = 3)
public void show_cart(){
    WebElement cart= driver.findElement(By.className("shopping_cart_link"));
    cart.click();
    WebElement product_added_to_cart=driver.findElement(By.className("inventory_item_name"));
    String actul_product_added=product_added_to_cart.getText();
    System.out.println(actul_product_added);
    String expected="Sauce Labs Onesie";
    Assert.assertEquals(actul_product_added,expected);

}
@Test(priority = 4)
public void checkout(){
    WebElement check_out= driver.findElement(By.id("checkout"));
    check_out.click();
    WebElement fristName=driver.findElement(By.id("first-name"));
    WebElement lastname=driver.findElement(By.id("last-name"));
    WebElement postalcode=driver.findElement(By.id("postal-code"));
    WebElement continue_button=driver.findElement(By.id("continue"));
    fristName.sendKeys("hima");
    lastname.sendKeys("leo");
    postalcode.sendKeys("4555");
    continue_button.click();
    WebElement totalprice=driver.findElement(By.className("summary_total_label"));
    System.out.println(totalprice.getText());
   String actulprice= totalprice.getText();
   String expected_price="Total: $8.63";
   Assert.assertEquals(actulprice,expected_price);
}
@Test(priority = 5)
public void finsh(){
    WebElement finish_button= driver.findElement(By.id("finish"));
    finish_button.click();
    WebElement finish_text=driver.findElement(By.className("complete-header"));
    System.out.println(finish_text.getText());
    String actul_message=finish_text.getText();
    String expected_message="Thank you for your order!";
    Assert.assertEquals(actul_message,expected_message);
}
}
