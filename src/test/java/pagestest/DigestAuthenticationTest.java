package pagestest;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DigestAuthenticationPage;

public class DigestAuthenticationTest extends BaseTest {

    @Test
    public void testDigestAuthWithCorrectCredentials() {
        DigestAuthenticationPage digestAuthPage = new DigestAuthenticationPage(driver);

        // Navigate with correct credentials
        digestAuthPage.navigateWithCredentials("admin", "admin");
        try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        // Verify page contains "Digest Auth"
        Assert.assertTrue(digestAuthPage.isPageContainsText("Digest Auth"),
                "Digest Auth page content is incorrect.");
    }
}
