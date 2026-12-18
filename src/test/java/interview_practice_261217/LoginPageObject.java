package interview_practice_261217;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageObject {
    WebDriver driver;

    // 1. Constructor
    public LoginPageObject(WebDriver driver) {
        this.driver = driver;
    }

    // 2. Locators
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By loginButton = By.cssSelector("Button[type='submit']");
    By successMessage = By.cssSelector(".flash.success");

    // 3. Actions
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickOnLogin() {
        driver.findElement(loginButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}
