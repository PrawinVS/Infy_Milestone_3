package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage {

    WebDriver driver;

    // Constructor
    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By allCheckboxes = By.xpath("//form[@id='checkboxes']/input");
    private By firstCheckbox = By.xpath("//form[@id='checkboxes']/input[1]");
    private By secondCheckbox = By.xpath("//form[@id='checkboxes']/input[2]");

    // Actions
    public List<WebElement> getAllCheckboxes() {
        return driver.findElements(allCheckboxes);
    }

    public WebElement getFirstCheckbox() {
        return driver.findElement(firstCheckbox);
    }

    public WebElement getSecondCheckbox() {
        return driver.findElement(secondCheckbox);
    }

    public boolean isFirstCheckboxSelected() {
        return getFirstCheckbox().isSelected();
    }

    public boolean isSecondCheckboxSelected() {
        return getSecondCheckbox().isSelected();
    }

    public void clickFirstCheckbox() {
        getFirstCheckbox().click();
    }

    public void clickSecondCheckbox() {
        getSecondCheckbox().click();
    }

    public boolean isElementAbsent(By locator) {
        return driver.findElements(locator).isEmpty();
    }
}
