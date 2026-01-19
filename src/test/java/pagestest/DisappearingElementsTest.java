package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DisappearingElementsPage;

public class DisappearingElementsTest extends BaseTest {

    @Test
    public void verifyAtLeastFourElementsAreVisible() {
        driver.get("https://the-internet.herokuapp.com/disappearing_elements");
        DisappearingElementsPage page = new DisappearingElementsPage(driver);

        // Verify at least 4 elements are visible
        Assert.assertTrue(page.isAtLeastFourElementsVisible(), "There should be at least 4 elements visible.");
    }
}
