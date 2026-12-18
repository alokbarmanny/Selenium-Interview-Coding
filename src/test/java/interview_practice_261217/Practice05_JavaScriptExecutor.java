package interview_practice_261217;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice05_JavaScriptExecutor {

    WebDriver driver;
    JavascriptExecutor js;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com");
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void javaScriptExecutorTest() {
        // Scroll down to bottom of page using JavaScript
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        // Scroll to top
        js.executeScript("window.scrollTo(0, 0)");
        // Click element
        WebElement javaScriptOnloadEventErrorLink = driver.findElement(By.xpath("//*[@id='content']/ul/li[41]/a"));
        js.executeScript("arguments[0].click()", javaScriptOnloadEventErrorLink);
        // Get title
        String title = (String) js.executeScript("return document.title");
        System.out.println(title);
        Assert.assertEquals(title, "Page with JavaScript errors on load");
        driver.navigate().back();
        // Scroll to Element
        WebElement multipleWindowsLink = driver.findElement(By.cssSelector("#content > ul > li:nth-child(49) > a"));
        js.executeScript("arguments[0].scrollIntoView(true)", multipleWindowsLink);
        // Get title
        String pageTitle = (String) js.executeScript("return document.title");
        System.out.println(pageTitle);
        Assert.assertEquals(pageTitle, "The Internet");
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
