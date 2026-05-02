package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import BaseTest.BaseTestClass;
import pageObjects.HomePage;


public class TC_02_AccountLogin extends BaseTestClass {
	
	@Test(groups = {"sanity","master"})
	void verify_Account_Login() {
		
	try {
	logger.info("Starting Account Login Test Case");
	HomePage hp = new HomePage(driver);
	logger.info("Home Page Object Created");
	hp.clickLoginLink();
	logger.info("Clicked on Login Button");
	hp.setLoginUsername(p.getProperty("login_username"));
	hp.setLoginPassword(p.getProperty("login_password"));
	logger.info("Login Credentials entered");
	hp.clickMainLoginButton();
	logger.info("Clicked on Main Login Button");
	String loggedInUsername = hp.checkLoggedinUser();
	logger.info("Captured Logged in Username");
	System.out.println(loggedInUsername);
	if(loggedInUsername.contains(p.getProperty("login_username"))) {
		Assert.assertTrue(true,"Test case Passed");
	}
	else {
		Assert.assertTrue(false,"Test case Failed");
       
	}
	}
	catch(Exception e) {
		logger.error("Exception occurred: " + e.getMessage());
	    Assert.fail("Test failed due to exception");
	}
	finally {
	    logger.info("Executing Logout");
	    try {
	        HomePage hp = new HomePage(driver);
	        hp.clickLogoutBtn();
	    } catch(Exception ex) {
	        logger.warn("Logout failed: " + ex.getMessage());
	    }
		
	logger.info("Finishing Account Login Test Case");
		
	}

}
}
