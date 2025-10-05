package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage extends BaseTest {
    private By loginBtn = By.id("login_Layer");
    private By emailField = By.xpath("//input[@type='text' and contains(@placeholder,'Email')]");
    private By passwordField = By.xpath("//input[@type='password']");
    private By submitBtn = By.xpath("//button[@type='submit']");

    public void login(String email, String password) {
        driver.findElement(loginBtn).click();
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(submitBtn).click();
    }
}
