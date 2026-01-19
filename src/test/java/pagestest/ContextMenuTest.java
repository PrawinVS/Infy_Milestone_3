package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContextMenuPage;

public class ContextMenuTest extends BaseTest {

    ContextMenuPage contextMenuPage;
    // Single Test Case: Verify right-click shows alert with correct text
    @Test
    public void verifyContextMenuRightClickShowsAlert() {
    	driver.get("https://the-internet.herokuapp.com/context_menu");
        ContextMenuPage contextMenuPage = new ContextMenuPage(driver);
        contextMenuPage.rightClickOnContextBox();

        Assert.assertTrue(contextMenuPage.isAlertPresent(),
                "Alert should be displayed after right-click.");

        Assert.assertEquals(
                contextMenuPage.getAlertText(),
                "You selected a context menu",
                "Unexpected alert text."
        );

        contextMenuPage.acceptAlert();
    }
}
