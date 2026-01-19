package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropPage {

    WebDriver driver;

    // Constructor
    public DragAndDropPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By boxA = By.id("column-a");
    private By boxB = By.id("column-b");

    // Actions
    public WebElement getBoxA() {
        return driver.findElement(boxA);
    }

    public WebElement getBoxB() {
        return driver.findElement(boxB);
    }

    public void dragAndDropBoxAToBoxB() {
        Actions actions = new Actions(driver);
        actions.dragAndDrop(getBoxA(), getBoxB()).perform();
    }

    public void dragBoxAToElement(WebElement target) {
        Actions actions = new Actions(driver);
        actions.clickAndHold(getBoxA()).moveToElement(target).release().perform();
    }

    public String getBoxAText() {
        return getBoxA().getText();
    }

    public String getBoxBText() {
        return getBoxB().getText();
    }
}
