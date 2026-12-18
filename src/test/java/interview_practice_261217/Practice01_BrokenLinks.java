package interview_practice_261217;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice01_BrokenLinks {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");
        driver.manage().window().maximize();
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void findBrokenLinksTest() throws Exception {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            if (url == null || url.isEmpty()) {
                System.out.println("SKIPPED - empty href");
                continue;
            }

            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                System.out.println("SKIPPED - non-http href: " + url);
                continue;
            }

            HttpURLConnection connection = null;
            try {
                URL linkUrl = URI.create(url).toURL();
                connection = (HttpURLConnection) linkUrl.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(10000);
                connection.setInstanceFollowRedirects(true);

                int responseCode = connection.getResponseCode();
                if (responseCode >= 400) {
                    System.out.println("BROKEN: " + url + " -Code: " + responseCode);
                } else {
                    System.out.println("VALID: " + url + " -Code: " + responseCode);
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + url + " - " + e.getClass().getSimpleName() +
                        ": " + e.getMessage());
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }
        System.out.println();
    }
}
