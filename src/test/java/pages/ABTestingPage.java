package pages;

import org.openqa.selenium.WebDriver;

public class ABTestingPage {

    WebDriver driver;

    public ABTestingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://the-internet.herokuapp.com/abtest");
    }
}
