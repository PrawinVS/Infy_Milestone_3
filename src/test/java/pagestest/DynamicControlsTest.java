package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicControlsPage;

public class DynamicControlsTest extends BaseTest {

    @Test
    public void verifyRemoveButtonHidesInputField() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        DynamicControlsPage dynamicPage = new DynamicControlsPage(driver);

        // Click the Remove button
        dynamicPage.clickRemoveButton();

        // Wait for the input field to disappear
        dynamicPage.waitForInputFieldToDisappear(5);

        // Verify the message
        Assert.assertTrue(dynamicPage.getMessageText().contains("It's gone!"),
                "The 'Remove' action did not work.");
    }
}
