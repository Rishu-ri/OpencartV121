package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BasePage.BaseClass;
import BaseTest.BaseTestClass;

public class ExtentReportManager implements ITestListener{
	
	public ExtentSparkReporter sparkReporter;
	public  ExtentReports   reports;
	public  ExtentTest  test;
	
	String repName;
	 
	 
	 public void onStart(ITestContext context) {
		 
		 String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.MM.ss").format(new Date());
		 
		 repName = "Test-Report-" +timeStamp+"html";
		    
		 sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myreport.html" + repName);
		 
		 sparkReporter.config().setDocumentTitle("Automation Report");
		 
		 sparkReporter.config().setReportName("Functional Testing");
		 
		 sparkReporter.config().setTheme(Theme.DARK);
		 
		 reports = new ExtentReports();
		 
		 reports.attachReporter(sparkReporter);
		 
		 reports.setSystemInfo("Application", "opencart");
		 
		 reports.setSystemInfo("Module", "Admin");
		 
		 reports.setSystemInfo("Sub Module", "Customers");
		 
		 reports.setSystemInfo("User Name", System.getProperty("user.name")); // This will return the current user name 
		 
		 reports.setSystemInfo("Environment", "QA");
		 
		 // Fetch OS and Browser from XML file dynamically 
		 
		String os =  context.getCurrentXmlTest().getParameter("os");
		  reports.setSystemInfo("Operating System", os);
		  
		    String browser = context.getCurrentXmlTest().getParameter("browser");
		    reports.setSystemInfo("Browser", browser);
		    
		    // Fetching included group names from XML file 
		    
		    java.util.List<String> includedGroups =context.getCurrentXmlTest().getIncludedGroups();
		    if(!includedGroups.isEmpty()) {
		    	reports.setSystemInfo("Groups", includedGroups.toString());
		    }
		    
		 
		  }
	 
	 
	   public void onTestSuccess(ITestResult result) {
		    // With the help of class name creating new entry in the report 
		   test = reports.createTest(result.getTestClass().getName());
		   // tes method and assigned group fetching in report
		   test.assignCategory(result.getMethod().getGroups());
		   test.log(Status.PASS,result.getName()+"got successfully executed");
		   
		  }

	   
	   public void onTestFailure(ITestResult result) {
		   
		// With the help of class name creating new entry in the report 
		   test = reports.createTest(result.getTestClass().getName());
		   // tes method and assigned group fetching in report
		   test.assignCategory(result.getMethod().getGroups());
		   test.log(Status.FAIL,result.getName()+"got failed");
		   test.log(Status.INFO,result.getThrowable().getMessage());
		   
		   try {
			   String imgPath = new BaseTestClass().captureScreen(result.getName());
			   test.addScreenCaptureFromPath(imgPath);
		   }
		   catch(Exception e1) {
			   e1.printStackTrace();
		   }
		  }
	 
	   public void onTestSkipped(ITestResult result) {
		    
		   test = reports.createTest(result.getClass().getName());
		   test.assignCategory(result.getMethod().getGroups());
		   test.log(Status.SKIP,"Test case skipped is"+result.getName());
		   test.log(Status.INFO,result.getThrowable().getMessage());
		   
		  }
	   
	   public void onFinish(ITestContext context) {
		    reports.flush();
		    
		    // code to open the report automatically
		    
		 String pathOfExtentReport = System.getProperty("user.dir")+"\\reports\\"+"myreport.html"+repName;
		 
		 File extentReport = new File (pathOfExtentReport);
		 
		 try {
			 
			 Desktop.getDesktop().browse(extentReport.toURI());
		 }
		 catch(Exception e) {
			 e.printStackTrace();
		 }
		    
		  }
		
	

}
