package stepDefinitions;

import config.ConfigReader;
import io.cucumber.java.en.When;
import pages.UploadResumePage;

public class ResumeSteps {
    UploadResumePage resumePage = new UploadResumePage();
    ConfigReader config = new ConfigReader();

    @When("user uploads a resume")
    public void user_uploads_a_resume() throws InterruptedException {
        resumePage.uploadResume(config.getProperty("resumePath1"));
    }
}
