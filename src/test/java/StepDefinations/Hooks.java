package StepDefinations;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {
    @Before
    public void setup() {
        initializeDriver();
    }

    @After
    public void teardown() {
        quitDriver();
    }
}