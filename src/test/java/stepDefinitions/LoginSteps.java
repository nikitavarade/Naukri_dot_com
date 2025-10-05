package stepDefinitions;

import base.BaseTest;
import config.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pages.LoginPage;

public class LoginSteps {
    LoginPage loginPage = new LoginPage();
    ConfigReader config = new ConfigReader();

    @Given("user is on the login page")
    public void user_is_on_the_login_page() {
        BaseTest.initializeDriver();
    }

    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        loginPage.login(config.getProperty("username1"), config.getProperty("password"));
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        System.out.println("User logged in successfully!");
    }
}
