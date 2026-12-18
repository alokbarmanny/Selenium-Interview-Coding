package interview_practice_261217;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice08_FrameHandling {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/iframe");
    }

    @Test
    public void frameHandlingTest() {
        List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
        // 2. Print total count
        System.out.println("Total iframes found: " + iframes.size());
        for (WebElement iframe : iframes) {
            String id = iframe.getAttribute("id");
            String name = iframe.getAttribute("name");
            String src = iframe.getAttribute("src");

            System.out.println("Iframe -> ID: " + id + " | Name: " + name + " | Src: " + src);
            // If id is null — switchTo().frame(null) throws error
            // Add null check:
            if (id != null && !id.isEmpty()) {
                driver.switchTo().frame(id);
            } else {
                driver.switchTo().frame(id);
                WebElement bodyTextElement = driver.findElement(By.xpath("//*[@id='tinymce']/p"));
                System.out.println("Actual Text: " + bodyTextElement.getText());
                Assert.assertEquals(bodyTextElement.getText(), "Your content goes here.");
                driver.switchTo().defaultContent(); // ← switch back
            }

        }

    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
