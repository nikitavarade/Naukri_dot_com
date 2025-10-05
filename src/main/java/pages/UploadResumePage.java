package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class UploadResumePage extends BaseTest {
    private By profileIcon = By.className("nI-gNb-icon-img");
    private By viewUpdateProfile = By.className("nI-gNb-info__sub-link");
    private By attachCV = By.id("attachCV");

    public void uploadResume(String filePath) throws InterruptedException {
        driver.findElement(profileIcon).click();
        Thread.sleep(2000);
        driver.findElement(viewUpdateProfile).click();
        Thread.sleep(2000);
        WebElement upload = driver.findElement(attachCV);
        upload.sendKeys(filePath);
    }
}
