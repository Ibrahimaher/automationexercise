package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src\\test\\java\\Resourses\\features\\Regiser_auto.feature",

        glue = "StepDefinations",

        tags = "@ValidRegister or @ValidLogin or @InvalidLogin",
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json"
        },

        monochrome = true
)
public class autorunner extends AbstractTestNGCucumberTests {
}