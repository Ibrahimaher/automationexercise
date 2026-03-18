package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Product_page extends Base_bage {
    WebElement product_btn;
    By product_btn_by=By.cssSelector("a[href='/products']");
    WebElement search;
    By search_by=By.id("search_product");
    WebElement submit_search;
    By submit_search_by=By.id("submit_search");
    WebElement add_to_cart;
    By add_to_cart_by=By.xpath("(//a[contains(@class, 'add-to-cart')])[1]");
    WebElement continue_button;
    By continue_button_by=By.className("btn-block");
    WebElement last_product;
    By last_product_by=By.xpath("(//i[@class='fa fa-shopping-cart'])[6]");

    public Product_page(WebDriver driver) {
        super(driver);
    }

    public void test_product(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        product_btn=driver.findElement(product_btn_by);
        product_btn.click();
        search=driver.findElement(search_by);
        search.sendKeys("T-shirt");
        submit_search=driver.findElement(submit_search_by);
        submit_search.click();
        add_to_cart=driver.findElement(add_to_cart_by);
        add_to_cart.click();
        continue_button = wait.until(ExpectedConditions.elementToBeClickable(continue_button_by));
        continue_button.click();
        last_product=driver.findElement(last_product_by);
        last_product.click();
        continue_button = wait.until(ExpectedConditions.elementToBeClickable(continue_button_by));
        continue_button.click();
    }
}
