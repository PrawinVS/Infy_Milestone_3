package pagestest;

import basetest.BaseTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ABTestingPage;

public class ABTestingTest extends BaseTest {
	@Test
    public void verifyABTestPageTitle() {
		ABTestingPage page = new ABTestingPage(driver);
        page.open();
        // Verify the page title is correct
        String expectedTitle = "The Internet";
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "The page title is incorrect.");
    }
    @Test
    public void verifyABTestHeader() {
        // Verify the page header is correct
    	ABTestingPage page = new ABTestingPage(driver);
        page.open();
        WebElement header = driver.findElement(By.tagName("h3"));
       // String expectedHeader = "A/B Test Variation 1";
        String actualHeader = header.getText();
        Assert.assertTrue(actualHeader.equals("A/B Test Control") ||
        		actualHeader.equals("A/B Test Variation 1"),
                "Unexpected Heading:  " + actualHeader);

    }
}
