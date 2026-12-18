package interview_practice_261217;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ScreenshotListener.class)
public class Practice06_Screenshot {

    public static WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com");
    }

    @Test
    public void failingTest() {
        // intentionally wrong assertion to trigger failure
        Assert.assertEquals("wrong", "correct");
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}