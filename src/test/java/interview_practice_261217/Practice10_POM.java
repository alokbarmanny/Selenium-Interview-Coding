package interview_practice_261217;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice10_POM {

    WebDriver driver;
    LoginPageObject loginPageObject;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
        loginPageObject = new LoginPageObject(driver);
    }

    @Test
    public void validLoginTest() {
        loginPageObject.enterUsername("tomsmith");
        loginPageObject.enterPassword("SuperSecretPassword!");
        loginPageObject.clickOnLogin();
        String successMsg = loginPageObject.getSuccessMessage();
        String cleanText = successMsg.split("\\R")[0].trim();
        Assert.assertEquals(cleanText, "You logged into a secure area!");
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
