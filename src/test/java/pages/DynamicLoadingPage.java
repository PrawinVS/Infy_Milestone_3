package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingPage {

    WebDriver driver;

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By startButton = By.xpath("//button[text()='Start']");
    private By finishText = By.id("finish");

    // Actions
    public void clickStart() {
        driver.findElement(startButton).click();
    }

    public String waitForFinishText(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        WebElement textElement = wait.until(ExpectedConditions.visibilityOfElementLocated(finishText));
        return textElement.getText();
    }
}
