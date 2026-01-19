package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DropdownPage;

public class DropdownTest extends BaseTest {

    @Test
    public void verifyDropdownSelection() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
        DropdownPage dropdownPage = new DropdownPage(driver);

        // Verify default selection
        Assert.assertEquals(dropdownPage.getSelectedOption(), "Please select an option",
                "The default option is not as expected.");

        // Select Option 1 and verify
        dropdownPage.selectOptionByText("Option 1");
        Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 1",
                "Failed to select 'Option 1'.");

        // Select Option 2 and verify
        dropdownPage.selectOptionByText("Option 2");
        Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 2",
                "Failed to select 'Option 2'.");
    }
}
