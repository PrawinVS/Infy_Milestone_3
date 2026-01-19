package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicLoadingPage;

public class DynamicLoadingTest extends BaseTest {

    @Test
    public void verifyDynamicLoadingDisplaysHelloWorld() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        DynamicLoadingPage dynamicPage = new DynamicLoadingPage(driver);

        // Click Start button
        dynamicPage.clickStart();

        // Wait for text to appear
        String text = dynamicPage.waitForFinishText(5);

        // Verify text
        Assert.assertTrue(text.contains("Hello World!"), "Dynamic loading did not work.");
    }
}
