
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

public class LoginStepDefinitions {

    WebDriver driver;

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {

        driver = Hooks.driver;

        driver.get(
            "https://practicetestautomation.com/practice-test-login/"
        );

        System.out.println("Login page opened");
    }

    @When("the user enters valid username and password")
    public void enterValidCredentials() {

        driver.findElement(By.id("username"))
              .sendKeys("student");

        driver.findElement(By.id("password"))
              .sendKeys("Password123");

        System.out.println("Valid credentials entered");
    }

    @When("the user enters valid username and invalid password")
    public void enterInvalidCredentials() {

        driver.findElement(By.id("username"))
              .sendKeys("student");

        driver.findElement(By.id("password"))
              .sendKeys("WrongPassword");

        System.out.println("Invalid credentials entered");
    }

    @When("the user clicks the login button")
    public void clickLoginButton() {

        driver.findElement(By.id("submit")).click();

        System.out.println("Login button clicked");
    }

    @Then("the user should successfully log in")
    public void verifySuccessfulLogin() {

        String pageText = driver.findElement(By.tagName("body"))
                                 .getText();

        Assert.assertTrue(
            pageText.contains("Logged In Successfully"),
            "Login was unsuccessful"
        );

        System.out.println("Login test passed");
    }

   @Then("an error message should be displayed")
    public void verifyErrorMessage() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        WebElement errorMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("error")
            )
        );

        String actualMessage = errorMessage.getText();

        Assert.assertEquals(
            actualMessage,
            "Your password is invalid!",
            "Incorrect error message"
        );

        System.out.println("Negative login test passed");
    }
}
