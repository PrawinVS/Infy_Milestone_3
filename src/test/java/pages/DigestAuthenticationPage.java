package pages;

import org.openqa.selenium.WebDriver;

public class DigestAuthenticationPage {

    WebDriver driver;

    // Constructor
    public DigestAuthenticationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Navigate to Digest Authentication page with credentials
    public void navigateWithCredentials(String username, String password) {
        String url = "https://" + username + ":" + password + "@the-internet.herokuapp.com/digest_auth";
        driver.get(url);
    }

    // Verify page content contains expected text
    public boolean isPageContainsText(String text) {
        return driver.getPageSource().contains(text);
    }
}
