package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseTest.BaseTestClass;
import pageObjects.HomePage;

public class TC_01_AccountSignup extends BaseTestClass{
	
	
	
	@Test(groups = {"regression","master"})
	void verify_AccountSignup() throws InterruptedException {
		
		logger.info("Starting TC001_Verify_Account_SignUp");
		
		try {
		HomePage homePageObject = new HomePage(driver);
		System.out.println(driver);
		homePageObject.clickSignUpLink();
		logger.info("Clicked on Sign Up Link");
		logger.info("Passing Username and Password");
		homePageObject.setUsername(generateRandomString());
		homePageObject.setPassword(generateRandomAlphanumbers());
		logger.info("Credentials passed succesfully");
		homePageObject.clickSignUpBtn();
		logger.info("Clicked on Sign Up Button");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	    String signUpResultText = alert.getText(); 
	    alert.accept();
	    logger.info("Alert Accepted");
	    if(signUpResultText.equals("Sign up successful.")) {
	    	logger.info("Test Case Passed");
	    	Assert.assertTrue(true);
	    }
	    else {
	    	logger.error("Test Failed");
	    	Assert.assertTrue(false);
	    }
		 
		}
		catch(Exception e) {
		    logger.error("Test failed due to exception: " + e.getMessage());
		    Assert.fail();
		}
		
		logger.info("Finishing TC001_Verify_Account_SignUp..");
	}
	
	
	

}