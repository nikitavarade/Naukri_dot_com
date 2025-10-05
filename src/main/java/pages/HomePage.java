package pages;

import base.BaseTest;
import org.openqa.selenium.By;

public class HomePage extends BaseTest {
    private By profileIcon = By.className("nI-gNb-icon-img");
    private By logoutBtn = By.xpath("//a[text()='Logout']");
    private By logo = By.xpath("//a[@alt='Naukri Logo']");

    public void logout() throws InterruptedException {
        driver.findElement(logo).click();
        Thread.sleep(2000);
        driver.findElement(profileIcon).click();
        Thread.sleep(2000);
        driver.findElement(logoutBtn).click();
    }
}
