package stepDefinitions;

import io.cucumber.java.en.Then;
import pages.HomePage;

public class ProfileSteps {
    HomePage homePage = new HomePage();

    @Then("user logs out successfully")
    public void user_logs_out_successfully() throws InterruptedException {
        homePage.logout();
    }
}
