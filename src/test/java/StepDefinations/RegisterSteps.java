package StepDefinations;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class RegisterSteps extends BaseTest {

    @When("I enter name {string} and signup email {string}")
    public void enterInitialSignup(String name, String email) {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String dynamicEmail = "hema" + timestamp + "@test.com";

        driver.findElement(By.cssSelector("input[data-qa='signup-name']")).sendKeys(name);
        driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys(dynamicEmail);
    }

    @And("I click the Signup button")
    public void clickSignup() {
        driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();
    }

    @Then("I should see the registration form")
    public void verifyRegistrationFormVisible() {
        boolean isVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_gender1"))).isDisplayed();
        Assert.assertTrue(isVisible, "Registration form not visible!");
    }

    @And("I fill the rest of details: {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void fillForm(String pass, String day, String month, String year, String fName, String lName, String addr, String country, String state, String city, String zip, String mob) {
        driver.findElement(By.id("id_gender1")).click();
        driver.findElement(By.id("password")).sendKeys(pass);
        new Select(driver.findElement(By.id("days"))).selectByVisibleText(day);
        new Select(driver.findElement(By.id("months"))).selectByVisibleText(month);
        new Select(driver.findElement(By.id("years"))).selectByVisibleText(year);
        driver.findElement(By.id("first_name")).sendKeys(fName);
        driver.findElement(By.id("last_name")).sendKeys(lName);
        driver.findElement(By.id("address1")).sendKeys(addr);
        new Select(driver.findElement(By.id("country"))).selectByVisibleText(country);
        driver.findElement(By.id("state")).sendKeys(state);
        driver.findElement(By.id("city")).sendKeys(city);
        driver.findElement(By.id("zipcode")).sendKeys(zip);
        driver.findElement(By.id("mobile_number")).sendKeys(mob);
    }

    @And("I click Create Account button")
    public void submitAccount() {
        driver.findElement(By.cssSelector("button[data-qa='create-account']")).click();
    }

    @Then("I verify account created {string}")
    public void verifyFinal(String expectedMsg) {
        String actualMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2[data-qa='account-created']"))).getText();
        Assert.assertEquals(actualMsg, expectedMsg.toUpperCase());
    }
}