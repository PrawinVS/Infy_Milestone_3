package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckboxesPage;

public class CheckboxesTest extends BaseTest {

    CheckboxesPage checkboxesPage;

    @BeforeMethod
    public void pageSetup() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        checkboxesPage = new CheckboxesPage(driver);
    }

    // Positive Test Case 1
    @Test(priority = 1)
    public void verifyInitialStateOfCheckboxes() {
        Assert.assertFalse(checkboxesPage.isFirstCheckboxSelected(),
                "First checkbox should not be selected initially.");

        Assert.assertTrue(checkboxesPage.isSecondCheckboxSelected(),
                "Second checkbox should be selected initially.");
    }

    // Positive Test Case 2
    @Test(priority = 2)
    public void verifySelectAndDeselectFirstCheckbox() {
        if (!checkboxesPage.isFirstCheckboxSelected()) {
            checkboxesPage.clickFirstCheckbox();
        }
        Assert.assertTrue(checkboxesPage.isFirstCheckboxSelected());

        checkboxesPage.clickFirstCheckbox();
        Assert.assertFalse(checkboxesPage.isFirstCheckboxSelected());
    }

    // Positive Test Case 3
    @Test(priority = 3)
    public void verifySelectAndDeselectSecondCheckbox() {
        if (checkboxesPage.isSecondCheckboxSelected()) {
            checkboxesPage.clickSecondCheckbox();
        }
        Assert.assertFalse(checkboxesPage.isSecondCheckboxSelected());

        checkboxesPage.clickSecondCheckbox();
        Assert.assertTrue(checkboxesPage.isSecondCheckboxSelected());
    }

    
}
