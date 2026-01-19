package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class BrokenImagesPage {

    private WebDriver driver;

    private By images = By.tagName("img");

    public BrokenImagesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open Broken Images page
    public void open() {
        driver.get("https://the-internet.herokuapp.com/broken_images");
    }

    // Business logic: find broken images
    public List<String> getBrokenImages() {
        List<String> brokenImages = new ArrayList<>();

        List<WebElement> imageElements = driver.findElements(images);

        for (WebElement img : imageElements) {
            String imgSrc = img.getAttribute("src");

            try {
                HttpURLConnection connection =
                        (HttpURLConnection) new URL(imgSrc).openConnection();
                connection.setRequestMethod("GET");
                connection.connect();

                if (connection.getResponseCode() != 200) {
                    brokenImages.add(imgSrc);
                }
            } catch (Exception e) {
                brokenImages.add(imgSrc);
            }
        }
        return brokenImages;
    }
}
