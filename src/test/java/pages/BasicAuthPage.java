package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasicAuthPage {

    private WebDriver driver;

    private By successMessage =
            By.xpath("//p[contains(text(),'Congratulations')]");

    public BasicAuthPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open page with credentials
    public void openWithCredentials(String username, String password) {
        String url = "https://" + username + ":" + password
                + "@the-internet.herokuapp.com/basic_auth";
        driver.get(url);
    }

    // Check success message
    public boolean isLoginSuccessful() {
        return !driver.findElements(successMessage).isEmpty();
    }
}
