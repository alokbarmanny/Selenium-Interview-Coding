package interview_practice_261217;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice04_MouseHover {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/hovers");
    }

    @Test
    public void mouseHoverTest() {
        WebElement image1 = driver.findElement(By.xpath("//*[@id='content']/div/div[1]"));
        WebElement image2 = driver.findElement(By.xpath("//*[@id='content']/div/div[2]"));
        WebElement image3 = driver.findElement(By.xpath("//*[@id='content']/div/div[3]"));
        System.out.println("Before Hover: Image 1 Text: " + image1.getText() + ", Image 2 Text: " + image2.getText()
                + ", Image 3 Text: " + image3.getText());
        Actions action = new Actions(driver);
        action.moveToElement(image1).perform();
        System.out.println("After Hover on Image 1: Image 1 Text: " + image1.getText());
        Assert.assertEquals(image1.getText(), "name: user1\nView profile");
        action.moveToElement(image2).perform();
        System.out.println("After Hover on Image 2: Image 2 Text: " + image2.getText());
        Assert.assertEquals(image2.getText(), "name: user2\nView profile");
        action.moveToElement(image3).perform();
        System.out.println("After Hover on Image 3: Image 3 Text: " + image3.getText());
        Assert.assertEquals(image3.getText(), "name: user3\nView profile");
    }

    @Test
    public void mouseHoverTestUsingLoop() {
        List<WebElement> images = driver.findElements(By.xpath("//*[@id='content']/div/div"));
        Actions action = new Actions(driver);
        int count = 1;
        for (WebElement image : images) {
            action.moveToElement(image).perform();
            System.out.println("After Hover on Image " + count + ": " + image.getText());
            count++;
        }
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
