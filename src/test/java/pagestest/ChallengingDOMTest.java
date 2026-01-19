package pagestest;

import basetest.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ChallengingDOMPage;

public class ChallengingDOMTest extends BaseTest {

    ChallengingDOMPage challengingDomPage;

    @BeforeMethod
    public void pageSetup() {
        driver.get("https://the-internet.herokuapp.com/challenging_dom");
        challengingDomPage = new ChallengingDOMPage(driver);
    }

    // Positive Test Case 1
    @Test(priority = 1)
    public void verifyButtonsPresenceAndFunctionality() {
        Assert.assertTrue(challengingDomPage.isBlueButtonDisplayed());
        Assert.assertTrue(challengingDomPage.isRedButtonDisplayed());
        Assert.assertTrue(challengingDomPage.isGreenButtonDisplayed());

        challengingDomPage.clickBlueButton();
        challengingDomPage.clickRedButton();
        challengingDomPage.clickGreenButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("challenging_dom"));
    }

    // Positive Test Case 2
    @Test(priority = 2)
    public void verifyTableStructure() {
        Assert.assertEquals(challengingDomPage.getTableHeaders().size(), 7);
        Assert.assertEquals(challengingDomPage.getTableRows().size(), 10);
    }

    // Positive Test Case 3
    @Test(priority = 3)
    public void verifySpecificTableRowContent() {
        String cellText = challengingDomPage.getFirstCellText();
        Assert.assertNotNull(cellText);
        Assert.assertFalse(cellText.isEmpty());
    }

    // Negative Test Case 1
    @Test(priority = 4)
    public void verifyNoExtraButtons() {
        Assert.assertEquals(challengingDomPage.getButtonCount(), 3);
    }

    // Negative Test Case 2
    @Test(priority = 5)
    public void verifyNonExistentElement() {
        Assert.assertTrue(
                challengingDomPage.isElementPresent(By.xpath("//nonexistent"))
        );
    }

    // Negative Test Case 3
    @Test(priority = 6)
    public void verifyNoExtraColumns() {
        Assert.assertTrue(challengingDomPage.getTableHeaders().size() <= 7);
    }
}
