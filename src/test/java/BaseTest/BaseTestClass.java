package BaseTest;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v143.filesystem.model.File;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTestClass {


	public  static WebDriver driver;
	public Logger logger;
	public Properties p;

	@SuppressWarnings("deprecation")
	@BeforeClass(groups = {"sanity","regression","DDT","master"})
	@Parameters({"os","browser"})
	public void setup(String os,String browser) throws IOException{
		
		// Loading config.properties file 
    	FileReader file = new FileReader(".//src/test//resources//config.properties");
		// .// represents current project location
		p = new Properties();
		p.load(file);
		logger =LogManager.getLogger(this.getClass());
		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")){
			
			System.out.println(" Remote Setup  Method");
			// Loading config.properties file 
			
	        DesiredCapabilities cap = new DesiredCapabilities();
	        
	        if(os.equalsIgnoreCase("Windows")) {
	        	 cap.setPlatform(Platform.WINDOWS);
	        }
	        else if(os.equalsIgnoreCase("Mac")) {
	        	cap.setPlatform(Platform.MAC);
	        }
	        else if(os.equalsIgnoreCase("Android")) {
	        	cap.setPlatform(Platform.ANDROID);
	        }
	        else if(os.equalsIgnoreCase("Linux")) {
	        	cap.setPlatform(Platform.LINUX);
	        }
	        else {
	        	System.out.println("No suchh OS found");
	        }
	        
	        switch(browser.toLowerCase()) {
			
			case "chrome":{
				logger.info(browser+"Launched");
				cap.setBrowserName("chrome");
				break;
			}
			case "edge":{
				logger.info(browser+"Launched");
				cap.setBrowserName("edge");
				break;
			}
			case "firefox":{
				logger.info(browser+"Launched");
				cap.setBrowserName("firefox");
				break;
			}
			default:{
				logger.info("Invalid Browser Launched");
				System.out.println("Invalid Browser Name..");
				return;
			}
			
			
	       
      
			
		}
		
	        // This will trigger the Selenium Grid 
	        // Launching the browser in Remote Environment
			driver = new RemoteWebDriver(new URL("http://192.168.0.195:4444"), cap);  
			driver.get(p.getProperty("appURL")); 
			logger.info("Browser Launched");
			driver.manage().deleteAllCookies();
			driver.manage().window().maximize();
			logger.info("Browser Maximized");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
			
		else if(p.getProperty("execution_env").equalsIgnoreCase("local")){
	    	
	    	System.out.println(" Local Setup  Method");
	   
			
	    	switch(browser.toLowerCase()) {
			
			case "chrome":{
				logger.info(browser+"Launched");
				driver = new ChromeDriver();
				break;
			}
			case "edge":{
				logger.info(browser+"Launched");
				driver = new EdgeDriver();
				break;
			}
			case "firefox":{
				logger.info(browser+"Launched");
				driver = new FirefoxDriver();
				break;
			}
			default:{
				logger.info("Invalid Browser Launched");
				System.out.println("Invalid Browser Name..");
				return;
			}
			}
			//Reading and launching url from properties file 
			
			driver.get(p.getProperty("appURL")); 
			logger.info("Browser Launched");
			driver.manage().deleteAllCookies();
			driver.manage().window().maximize();
			logger.info("Browser Maximized");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		}
	   
	
	@AfterClass(groups = {"sanity","regression","DDT","master"})
	public void tearDown() {
		System.out.println("Tear Down Method");
		driver.quit();
		logger.info("Driver closed");
	}
	
	
	@SuppressWarnings("deprecation")
	public String generateRandomString() {
	
	 String generatedString = RandomStringUtils.randomAlphabetic(5);
	 return generatedString;

}
	
	@SuppressWarnings("deprecation")
	public String generateRandomNumber() {
		
		String generatedNumber = RandomStringUtils.randomNumeric(6);
		return generatedNumber;
		
	}
	
	@SuppressWarnings("deprecation")
	public String generateRandomAlphanumbers() {
		
		String generatedString1 = RandomStringUtils.randomAlphabetic(5);
		String generatedNumber1 = RandomStringUtils.randomNumeric(6);
		
		return generatedString1+generatedNumber1;
	}
	
	public String captureScreen(String tname) {
		
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new java.util.Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		
		java.io.File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\" + tname + " " + timeStamp;
		
		java.io.File targetFile = new java.io.File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
		
		
		
	}
	
	
}
