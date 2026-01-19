package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage {

    WebDriver driver;

    // Constructor
    public DropdownPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locator
    private By dropdown = By.id("dropdown");

    // Actions
    public WebElement getDropdownElement() {
        return driver.findElement(dropdown);
    }

    public String getSelectedOption() {
        Select select = new Select(getDropdownElement());
        return select.getFirstSelectedOption().getText();
    }

    public void selectOptionByText(String optionText) {
        Select select = new Select(getDropdownElement());
        select.selectByVisibleText(optionText);
    }

    public boolean isOptionAvailable(String optionText) {
        Select select = new Select(getDropdownElement());
        return select.getOptions().stream().anyMatch(opt -> opt.getText().equals(optionText));
    }
}
