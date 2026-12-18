package interview_practice_261217;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice03_DragAndDrop {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        driver.manage().window().maximize();
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void dragAndDropTest() {
        WebElement elementA = driver.findElement(By.cssSelector("div#column-a"));
        WebElement elementB = driver.findElement(By.cssSelector("div#column-b"));
        Actions action = new Actions(driver);
        System.out.println("Before Drag and Drop: Text A: " + elementA.getText() + ", Text B: " + elementB.getText());
        action.dragAndDrop(elementA, elementB).perform();
        System.out.println("After Drag and Drop: Text A: " + elementA.getText() + ", Text B: " + elementB.getText());
    }
}
