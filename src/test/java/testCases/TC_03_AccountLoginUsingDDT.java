package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.BaseTestClass;
import pageObjects.HomePage;
import utilities.DataProviders;

public class TC_03_AccountLoginUsingDDT extends BaseTestClass{
	
	@Test(dataProvider="LoginData",dataProviderClass = DataProviders.class,groups = {"DDT","master"})
	void verify_Account_Login(String username,String password, String status) {
		
	try {
	logger.info("Starting Account Login Test Case");
	HomePage hp = new HomePage(driver);
	logger.info("Home Page Object Created");
	hp.clickLoginLink();
	logger.info("Clicked on Login Button");
	hp.setLoginUsername(username); // Data fetched from data Provider
	hp.setLoginPassword(password); // Data fetched from data Provider
	logger.info("Login Credentials entered");
	hp.clickMainLoginButton();
	logger.info("Clicked on Main Login Button");
	String loggedInUsername = hp.checkLoggedinUser();
	logger.info("Captured Logged in Username");
	System.out.println(loggedInUsername);
	if(loggedInUsername.contains(username)&& status.equals("valid")) {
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
