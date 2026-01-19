package pagestest;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.BasicAuthPage;
import basetest.BaseTest;

public class BasicAuthTest extends BaseTest {
	
	@Test
    public void testValidCredentials() {
		try {
        //  Create page object
        BasicAuthPage basicAuthPage = new BasicAuthPage(driver);

        //  Call method correctly
        basicAuthPage.openWithCredentials("admin", "admin");
        
		Thread.sleep(2000);
		
        // Assertion
        Assert.assertTrue(
                basicAuthPage.isLoginSuccessful(),
                "Login should succeed with valid credentials"
        );
    }
	 catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}