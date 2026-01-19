package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EntryAdPage {

    WebDriver driver;

    public EntryAdPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By modalCloseButton = By.xpath("//div[@class='modal']//a[text()='Close']");
    private By content = By.id("content");

    // Actions
    public boolean isCloseButtonDisplayed() {
        return driver.findElement(modalCloseButton).isDisplayed();
    }

    public void clickCloseButton() {
        driver.findElement(modalCloseButton).click();
    }

    public boolean isContentDisplayed() {
        return driver.findElement(content).isDisplayed();
    }
}
