
package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Then;

public class ScenarioOutlineLoginSteps {

    WebDriver driver;

    @Then("the user should see {string}")
    public void verifyLoginMessage(String expectedMessage) {

        driver = Hooks.driver;

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        WebElement message;

        if (expectedMessage.equals("Logged In Successfully")) {

            message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.tagName("h1")
                )
            );

        } else {

            message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("error")
                )
            );
        }

        String actualMessage = message.getText();

        Assert.assertEquals(actualMessage, expectedMessage);

        System.out.println("Expected: " + expectedMessage);
        System.out.println("Actual: " + actualMessage);
    }
}
