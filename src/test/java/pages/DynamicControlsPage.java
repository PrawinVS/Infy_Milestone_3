package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicControlsPage {

    WebDriver driver;

    public DynamicControlsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By removeButton = By.xpath("//button[text()='Remove']");
    private By inputField = By.xpath("//input[@type='text']");
    private By message = By.id("message");

    // Actions
    public void clickRemoveButton() {
        driver.findElement(removeButton).click();
    }

    public void waitForInputFieldToDisappear(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(inputField));
    }

    public String getMessageText() {
        return driver.findElement(message).getText();
    }

    public boolean isInputFieldDisplayed() {
        return driver.findElement(inputField).isDisplayed();
    }
}
