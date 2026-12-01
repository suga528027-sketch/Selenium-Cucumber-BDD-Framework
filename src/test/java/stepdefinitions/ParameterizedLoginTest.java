
package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ParameterizedLoginTest {

    WebDriver driver;

    @Given("the user opens the login application")
    public void openLoginApplication() {

        driver = Hooks.driver;

        driver.get(
            "https://practicetestautomation.com/practice-test-login/"
        );
    }

    @When("the user enters username {string} and password {string}")
    public void enterCredentials(String username, String password) {

        driver.findElement(By.id("username"))
              .sendKeys(username);

        driver.findElement(By.id("password"))
              .sendKeys(password);

        System.out.println("Username entered: " + username);
    }

    @When("the user submits the login form")
    public void submitLoginForm() {

        driver.findElement(By.id("submit")).click();
    }

    @Then("the user should see the successful login message")
    public void verifySuccessfulLogin() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.tagName("h1")
            )
        );

        Assert.assertEquals(
            message.getText(),
            "Logged In Successfully"
        );
    }

    @Then("the user should see the invalid password message")
    public void verifyInvalidPassword() {

        verifyError("Your password is invalid!");
    }

    @Then("the user should see the invalid username message")
    public void verifyInvalidUsername() {

        verifyError("Your username is invalid!");
    }

    private void verifyError(String expectedMessage) {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        WebElement error = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("error")
            )
        );

        Assert.assertEquals(
            error.getText(),
            expectedMessage
        );
    }
}
