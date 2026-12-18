package interview_practice_261217;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice07_DropDown {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dropdown");
    }

    @Test
    public void selectClassDropdownTest() {
        String selectedOption;
        WebElement dropDownLists = driver.findElement(By.cssSelector("select#dropdown"));
        Select select = new Select(dropDownLists);
        select.selectByVisibleText("Option 1");
        selectedOption = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedOption, "Option 1");
        select.selectByIndex(2);
        selectedOption = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedOption, "Option 2");
        select.selectByValue("1");
        selectedOption = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedOption, "Option 1");
    }

    @Test
    public void bootstrapDropdownTest() {
        WebElement dropDown = driver.findElement(By.xpath("//*[@id='dropdown']"));
        List<WebElement> dropDownLists = driver.findElements(By.xpath("//*[@id='dropdown']/option"));
        dropDown.click();
        for (WebElement ddOption : dropDownLists) {
            ddOption.click();
            System.out.println(ddOption.getText() + " is selected");
        }
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
