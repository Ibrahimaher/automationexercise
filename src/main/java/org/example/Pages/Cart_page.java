package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class Cart_page extends Base_bage {
    WebElement cart_button;
    By cart_button_by=By.cssSelector("a[href$='/view_cart']");
    WebElement delete;
    By delete_by=By.xpath("(//a[@class='cart_quantity_delete'])[1]");
    List<WebElement> cart_product;
    By cart_product_by=By.cssSelector("table tbody tr");
    WebElement checkout_btn;
    By checkout_btn_by=By.className("check_out");
    WebElement place_order;
    By place_order_by=By.cssSelector("a[href$='/payment']");
    SoftAssert softAssert=new SoftAssert();

    public Cart_page(WebDriver driver) {
        super(driver);
    }

    public void test_cart()  {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        cart_button=driver.findElement(cart_button_by);
        cart_button.click();
        cart_product=driver.findElements(cart_product_by);
        int product_size_b_delete=cart_product.size();
        System.out.println(product_size_b_delete);
        delete=driver.findElement(delete_by);
        delete.click();
        wait.until(d -> d.findElements(cart_product_by).size() < product_size_b_delete);
        cart_product = driver.findElements(cart_product_by);
        int product_size_a_delete = cart_product.size();

            System.out.println(product_size_a_delete);
            softAssert.assertEquals(product_size_b_delete, product_size_a_delete + 1);
            softAssert.assertAll();

    }
    public void proceed_to_checkout(){
        checkout_btn= driver.findElement(checkout_btn_by);
        checkout_btn.click();
        place_order=driver.findElement(place_order_by);
        place_order.click();
    }
}
