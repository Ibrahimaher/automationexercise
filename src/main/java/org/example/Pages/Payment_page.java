package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

public class Payment_page extends Base_bage{
    WebElement name_on_card;
    By name_on_card_by=By.cssSelector("input[name='name_on_card']");
    WebElement card_number;
    By card_number_by=By.className("card-number");
    WebElement cvv;
    By cvv_by=By.className("card-cvc");
    WebElement expire_month;
    By expire_month_by=By.className("card-expiry-month");
    WebElement expire_year;
    By expire_year_by=By.className("card-expiry-year");
    WebElement submit_btn;
    By submit_btn_by=By.id("submit");
    WebElement order_message;
    By order_message_by=By.className("text-center");
    SoftAssert soft=new SoftAssert();

    public Payment_page(WebDriver driver) {
        super(driver);
    }

    public void tes_payment(){
        name_on_card=driver.findElement(name_on_card_by);
        name_on_card.sendKeys("ibrahim taher");
        card_number=driver.findElement(card_number_by);
        card_number.sendKeys("1598765489745632");
        cvv=driver.findElement(cvv_by);
        cvv.sendKeys("384");
        expire_month=driver.findElement(expire_month_by);
        expire_month.sendKeys("12");
        expire_year=driver.findElement(expire_year_by);
        expire_year.sendKeys("2027");
        submit_btn=driver.findElement(submit_btn_by);
        submit_btn.click();
        order_message=driver.findElement(order_message_by);
      System.out.println(order_message.getText());
      String actul_message=order_message.getText();
      String expected_message="ORDER PLACED!";
      soft.assertEquals(actul_message,expected_message);
      soft.assertAll();

  }
}
