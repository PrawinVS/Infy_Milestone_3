package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.EntryAdPage;

public class EntryAdTest extends BaseTest {

    @Test
    public void verifyEntryAdCanBeClosed() {
        driver.get("https://the-internet.herokuapp.com/entry_ad");

        EntryAdPage entryAdPage = new EntryAdPage(driver);

        // Verify close button is displayed
        Assert.assertTrue(entryAdPage.isCloseButtonDisplayed(), "Entry ad close button is not displayed.");

        // Close the modal
        entryAdPage.clickCloseButton();

        // Verify content is visible after closing the modal
        Assert.assertTrue(entryAdPage.isContentDisplayed(), "Content is not displayed after closing the ad.");
    }
}
