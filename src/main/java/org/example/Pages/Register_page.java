package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

public class Register_page extends Base_bage {


    WebElement register_or_button;
    By register_or_button_by= By.cssSelector("a[href='/login']");
    WebElement name;
    By name_by=By.cssSelector("input[data-qa*='signup-name']");
    WebElement email;
    By email_by=By.cssSelector("input[data-qa*='signup-email']");
    WebElement signup_button;
    By signup_button_by=By.cssSelector("button[data-qa='signup-button']");
    WebElement radio;
    By radio_by=By.id("id_gender1");
    WebElement password;
    By password_by=By.id("password");
    WebElement days_menu;
    By days_manu_by=By.id("days");
    Select select;
    WebElement month_menu;
    By month_menu_by=By.id("months");
    WebElement years_menu;
    By years_menu_by=By.id("years");
    WebElement user_type;
    By user_type_by=By.id("newsletter");
    WebElement frist_name;
    By frist_name_by=By.id("first_name");
    WebElement last_name;
    By last_name_by=By.id("last_name");
    WebElement company;
    By company_by=By.id("company");
    WebElement address;
    By address_by=By.id("address1");
    WebElement address2;
    By address_by2=By.id("address2");
    WebElement country_menu;
    By country_menu_by=By.id("country");
    WebElement state;
    By state_BY =By.id("state");
    WebElement city;
    By city_BY =By.id("city");
    WebElement zipcode;
    By zipcode_BY =By.id("zipcode");
    WebElement mobile_number;
    By mobile_number_BY =By.id("mobile_number");
    WebElement create_account_btn;
    By create_account_btn_by=By.cssSelector("button[data-qa='create-account']");
    WebElement signup_message;
    By signup_message_by=By.cssSelector("h2[class='title text-center'] b");
    WebElement home_btn;
    By home_btn_by=By.cssSelector("li:nth-child(1) a:nth-child(1)");
    SoftAssert soft=new SoftAssert();

    public Register_page(WebDriver driver) {
        super(driver);
    }

    public void enterBasicInfo() {
        register_or_button=driver.findElement(register_or_button_by);
        register_or_button.click();
        name=driver.findElement(name_by);
        name.sendKeys("ibrahim");
        email=driver.findElement(By.cssSelector("input[data-qa*='signup-email']"));
        email.sendKeys("itaher21678@gmail.com");
        signup_button=driver.findElement(signup_button_by);
        signup_button.click();
    }
    public void enter_register_form(){
        radio=driver.findElement(radio_by);
        radio.click();
        password=driver.findElement(password_by);
        password.sendKeys("ibrahim123456");
        days_menu=driver.findElement(days_manu_by);
        select=new Select(days_menu);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value='5';", days_menu);
        month_menu=driver.findElement(month_menu_by);
        select=new Select(month_menu);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value='February';", month_menu);        years_menu=driver.findElement(years_menu_by);
        select=new Select(years_menu);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value='2002';", years_menu);        user_type=driver.findElement(user_type_by);
        user_type.click();
        frist_name=driver.findElement(frist_name_by);
        frist_name.sendKeys("ibrahim");
        last_name=driver.findElement(last_name_by);
        last_name.sendKeys("taher");
        company=driver.findElement(company_by);
        company.sendKeys("NTI");
        address=driver.findElement(address_by);
        address.sendKeys("cairo-egypt");
        address2=driver.findElement(address_by2);
        address2.sendKeys("cairo-egypt222");
        country_menu=driver.findElement(country_menu_by);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", country_menu);
        select=new Select(country_menu);
        select.selectByVisibleText("Canada");
        state=driver.findElement(state_BY);
        state.sendKeys("elmarg");
        city=driver.findElement(city_BY);
        city.sendKeys("Cairo");
        zipcode=driver.findElement(zipcode_BY);
        zipcode.sendKeys("4555");
        mobile_number=driver.findElement(mobile_number_BY);
        mobile_number.sendKeys("01029658848");
        create_account_btn=driver.findElement(create_account_btn_by);
        create_account_btn.click();
        signup_message=driver.findElement(signup_message_by);
        String actual_message= signup_message.getText();
        System.out.println(actual_message);
        String expected_message="ACCOUNT CREATED!";
        soft.assertEquals(actual_message,expected_message);
        soft.assertAll();
        home_btn=driver.findElement(home_btn_by);
        home_btn.click();
    }

}
