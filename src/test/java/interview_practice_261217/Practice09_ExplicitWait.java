package interview_practice_261217;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice09_ExplicitWait {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void explicitWaitTest() {
        WebElement startButton = driver.findElement(By.cssSelector("#start > button"));
        startButton.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
        WebElement helloWorld = driver.findElement(By.xpath("//*[@id='finish']/h4"));
        System.out.println("Hiden Text: " + helloWorld.getText());
        Assert.assertEquals(helloWorld.getText(), "Hello World!");
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
