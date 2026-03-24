package StepDefinations;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class LoginSteps2 extends BaseTest {

    @Given("I am on the Signup-Login page")
    public void goToSignup() {
        driver.get("https://automationexercise.com/login");
    }

    @When("I enter login email {string} and login password {string}")
    public void enterLogin(String email, String password) {
        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys(email);
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys(password);
    }

    @And("I click the login button")
    public void clickLogin() {
        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();
    }

    @Then("I verify user is logged in as {string}")
    public void verifyLogin(String expectedName) {
        String actualName = driver.findElement(By.xpath("//i[@class='fa fa-user']/parent::a/b")).getText();
        Assert.assertEquals(actualName, expectedName);
    }
    @Then("I should see error message {string}")
    public void verifyErrorMessage(String expectedError) {
        WebElement errorElement = driver.findElement(By.xpath("//form[@action='/login']/p"));
        String actualError = errorElement.getText();

        Assert.assertEquals(actualError, expectedError, "Error message mismatch!");
        System.out.println("Error verified: " + actualError);
    }
}