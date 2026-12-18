package interview_practice_261217;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice02_MultipleWindows {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/windows");
        driver.manage().window().maximize();
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void multipleWindowsHandleTest() {
        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.xpath("//a[@href='/windows/new']")).click();

        Set<String> allWindows = driver.getWindowHandles();
        for (String childWindow : allWindows) {
            System.out.println(childWindow);
            if (childWindow.equals(parentWindow)) {
                continue;
            } else {
                driver.switchTo().window(childWindow);
                String newWindowText = driver.findElement(By.xpath("//div[@class='example']/h3")).getText();
                System.out.println("New Window Text: " + newWindowText);
                Assert.assertEquals(newWindowText, "New Window");
                driver.close();
                driver.switchTo().window(parentWindow);
                String parentWindowText = driver.findElement(By.xpath("//*[@id='content']/div/h3")).getText();
                System.out.println("Parent Window Text: " + parentWindowText);
                Assert.assertEquals(parentWindowText, "Opening a new window");
            }
        }
    }
}
