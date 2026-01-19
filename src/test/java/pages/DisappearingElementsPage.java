package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DisappearingElementsPage {

    WebDriver driver;

    // Constructor
    public DisappearingElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locator
    private By menuItems = By.cssSelector("ul > li > a");

    // Actions
    public List<WebElement> getMenuItems() {
        return driver.findElements(menuItems);
    }

    public boolean isAtLeastFourElementsVisible() {
        return getMenuItems().size() >= 4;
    }

    public boolean canAllFiveElementsAppearAfterRefresh(int maxAttempts) {
        for (int i = 0; i < maxAttempts; i++) {
            driver.navigate().refresh();
            if (getMenuItems().size() == 5) {
                return true;
            }
        }
        return false;
    }

    public void clickMenuItem(WebElement menuItem) {
        menuItem.click();
    }

    public void navigateBack() {
        driver.navigate().back();
    }
}
