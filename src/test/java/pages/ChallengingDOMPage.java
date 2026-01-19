package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ChallengingDOMPage {

    WebDriver driver;

    // Constructor
    public ChallengingDOMPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By blueButton = By.xpath("//a[@class='button']");
    private By redButton = By.xpath("//a[@class='button alert']");
    private By greenButton = By.xpath("//a[@class='button success']");

    private By tableHeaders = By.xpath("//table/thead/tr/th");
    private By tableRows = By.xpath("//table/tbody/tr");
    private By firstCell = By.xpath("//table/tbody/tr[1]/td[1]");
    private By allButtons = By.xpath("//a[contains(@class, 'button')]");

    // Actions
    public boolean isBlueButtonDisplayed() {
        return driver.findElement(blueButton).isDisplayed();
    }

    public boolean isRedButtonDisplayed() {
        return driver.findElement(redButton).isDisplayed();
    }

    public boolean isGreenButtonDisplayed() {
        return driver.findElement(greenButton).isDisplayed();
    }

    public void clickBlueButton() {
        driver.findElement(blueButton).click();
    }

    public void clickRedButton() {
        driver.findElement(redButton).click();
    }

    public void clickGreenButton() {
        driver.findElement(greenButton).click();
    }

    public List<WebElement> getTableHeaders() {
        return driver.findElements(tableHeaders);
    }

    public List<WebElement> getTableRows() {
        return driver.findElements(tableRows);
    }

    public String getFirstCellText() {
        return driver.findElement(firstCell).getText();
    }

    public int getButtonCount() {
        return driver.findElements(allButtons).size();
    }

    public boolean isElementPresent(By locator) {
        return driver.findElements(locator).isEmpty();
    }
}
