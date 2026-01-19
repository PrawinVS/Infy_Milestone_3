package pagestest;

import basetest.BaseTest;
import pages.BrokenImagesPage;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class BrokenImagesTest extends BaseTest {

    // Positive Test Case
    @Test
    public void verifyBrokenImagesArePresent() {

        BrokenImagesPage brokenImagesPage = new BrokenImagesPage(driver);
        brokenImagesPage.open();

        List<String> brokenImages = brokenImagesPage.getBrokenImages();

        Assert.assertTrue(
                brokenImages.size() > 0,
                "Expected broken images on the page, but none were found."
        );

        System.out.println("Broken images detected:");
        brokenImages.forEach(System.out::println);
    }
}
