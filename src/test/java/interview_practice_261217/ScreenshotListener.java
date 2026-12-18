package interview_practice_261217;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            WebDriver driver = Practice06_Screenshot.driver;

            // 1. Cast driver to TakesScreenshot and capture as a temporary File
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // 2. Define destination path and copy the file
            String path = "D:/Development Projects/Repos/alokbarmanny/Selenium-Interview-Coding/screenshots/";
            Files.copy(srcFile.toPath(), new File(path + result.getName() + ".png").toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved: " + result.getName());
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
