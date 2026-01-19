package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DragAndDropPage;
import org.openqa.selenium.By;

public class DragAndDropTest extends BaseTest {

    @Test
    public void verifyDragAndDropFunctionality() {
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        DragAndDropPage dragDropPage = new DragAndDropPage(driver);

        // Perform drag-and-drop
        dragDropPage.dragAndDropBoxAToBoxB();

        // Verify boxes' text swapped
        Assert.assertEquals(dragDropPage.getBoxAText(), "B", "Box A should contain 'B' after drag and drop.");
        Assert.assertEquals(dragDropPage.getBoxBText(), "A", "Box B should contain 'A' after drag and drop.");
    }

    @Test
    public void verifyInvalidDragOperation() {
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        DragAndDropPage dragDropPage = new DragAndDropPage(driver);

        // Drag Box A to invalid element (page title)
        dragDropPage.dragBoxAToElement(driver.findElement(By.xpath("//h3[text()='Drag and Drop']")));

        // Verify boxes remain unchanged
        Assert.assertEquals(dragDropPage.getBoxAText(), "A", "Box A should remain unchanged after invalid drag.");
        Assert.assertEquals(dragDropPage.getBoxBText(), "B", "Box B should remain unchanged after invalid drag.");
    }
}
