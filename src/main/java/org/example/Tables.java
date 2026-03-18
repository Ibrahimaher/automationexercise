package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class Tables {
   List< WebElement> items;
   List<WebElement> prices;
   List<WebElement>rank;
    List<WebElement>country;
    WebElement menu;
    List<WebElement>population;

    WebDriver driver;
    @BeforeClass
    public void init_driver(){
        driver=new FirefoxDriver();
        driver.get("https://practice-automation.com/tables/");
    }
    @Test(priority = 0)
    public void test_frist_table(){
        // بنحدد أول جدول في الصفحة [1] وبعدين بنجيب الصفوف بتاعته
        // استخدمنا tr[td] عشان نتخطى صف العنوان (Header) ونجيب صفوف البيانات بس
        items = driver.findElements(By.xpath("(//table)[1]//tr[td]/td[1]"));
        prices = driver.findElements(By.xpath("(//table)[1]//tr[td]/td[2]"));

        for (int i = 0; i < items.size(); i++){
            System.out.println(items.get(i).getText() + " " + prices.get(i).getText());
        }
    }
    @Test(priority = 1)
   public void test_sorted_table(){
rank=driver.findElements(By.xpath("(//table)[2]//tr[td]/td[1]"));
country=driver.findElements(By.xpath("(//table)[2]//tr[td]/td[2]"));
population=driver.findElements(By.xpath("(//table)[2]//tr[td]/td[3]"));
for (int i=0;i<rank.size();i++){
    System.out.println(rank.get(i).getText()+" "+country.get(i).getText()+" "+population.get(i).getText());
        }
   }
@Test(priority = 2)
public void test_sorted_table_after_increasing(){

   menu=driver.findElement(By.id("dt-length-0"));

    Select select=new Select(menu);
    select.selectByIndex(2);
    test_sorted_table();
}
}
