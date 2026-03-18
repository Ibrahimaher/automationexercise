package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class calander {
    WebElement calnder;
    WebDriver driver;
    WebElement years;
    WebElement month_button;
    WebElement submit;
    List<WebElement>month;
    List<WebElement>days;
   List< WebElement> allyears;
    @BeforeClass
    public void init_driver() {
        driver=new FirefoxDriver();
        driver.get("https://practice-automation.com/calendars/");
    }
  @Test
  public void test_caleander(){

calnder=driver.findElement(By.id("g1065-1-selectorenteradate"));
calnder.click();
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
years=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".dp-focusable.dp-cal-year.dp-cal-dropdown")));
 years.click();
      wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".dp-year")));

      allyears=driver.findElements(By.cssSelector(".dp-year"));
      for (WebElement year : allyears) {
          if (year.getText().equals("2002")) {
              year.click();
              break;
          }
      }
      month_button=driver.findElement(By.cssSelector(".dp-focusable.dp-cal-month.dp-cal-dropdown"));
      month_button.click();
      wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".dp-month")));

      month=driver.findElements(By.cssSelector(".dp-month"));
      for (WebElement monthes : month) {
          if (monthes.getText().equals("February")) {
              monthes.click();
              break;
          }
      }
      try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

      // 2. استنى ظهور الأيام وهاتهم في اللستة
      wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".dp-day")));
      days = driver.findElements(By.cssSelector(".dp-day"));

      for (WebElement day : days) {
          try {
              if (day.getText().equals("5")) {
                  day.click();
                  break; // مهم جداً: اخرج من اللوب عشان متدورش في عناصر قديمة
              }
          } catch (StaleElementReferenceException e) {
              // لو حصلت المشكلة، هات الأيام تاني وحاول مرة أخيرة
              days = driver.findElements(By.cssSelector(".dp-day"));
              // (اختياري: ممكن تعيد اللوب هنا)
          }
      }

      // 3. تعديل الـ Submit بـ Locator ثابت (نصيحة National Technology)
      // الـ fdprocessedid اللي كنت مستخدمه بيتغير كل مرة، وده غلط
      submit = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Submit']")));
      submit.click();
    }
    @AfterClass
    public void closedriver(){
        driver.close();
    }
}
