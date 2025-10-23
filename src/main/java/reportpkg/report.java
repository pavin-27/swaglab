package reportpkg;


	

	import java.io.File;
	import java.io.IOException;

	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.io.FileHandler;
	import org.testng.Assert;
	import org.testng.ITestResult;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.Status;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import com.aventstack.extentreports.reporter.configuration.Theme;

import basepkg.baseclass;





	public class report {
	    public static WebDriver driver;
	    public static ExtentSparkReporter reporter;
	    public static ExtentReports extent;
	    public static ExtentTest test;
	  // String url = "https://www.saucedemo.com/";

	    @BeforeTest
	    public static  ExtentReports repo(){
	        reporter = new ExtentSparkReporter("./Reports/LoginReport.html");
	        reporter.config().setDocumentTitle("Automation Report");
	        reporter.config().setReportName("Functional Test");
	        reporter.config().setTheme(Theme.DARK);

	        extent = new ExtentReports();
	        extent.attachReporter(reporter);
	        extent.setSystemInfo("Hostname", "localhost");
	        extent.setSystemInfo("OS", "Windows 11");
	        extent.setSystemInfo("Browser", "Chrome");
	        

	        driver = new ChromeDriver();
	        return extent;
	        
	      
	    }
	   
		
		@AfterMethod
		public void browserclose(ITestResult result) throws IOException
		{
			if(result.getStatus()==ITestResult.FAILURE)
			{
				test.log(Status.FAIL,"failed test is "+result.getName());
				test.log(Status.FAIL, "failed test is "+result.getThrowable());
				
				//String screenshotpath = screenmethod(driver,result.getName());
				//test.addScreenCaptureFromPath(screenshotpath);
				
			}
			else if(result.getStatus()==ITestResult.SKIP)
			{
				test.log(Status.SKIP, "skipped test is "+result.getName());
			}
			else if(result.getStatus()==ITestResult.SUCCESS)
			{
				test.log(Status.PASS, "passed test is "+result.getName());
			}	
		}
		
		public static String screenmethod(WebDriver driver, String screenshotname) throws IOException
		{
		
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			
			String destination ="C:\\Users\\PAVIN P\\Desktop\\saucedemo\\Reports"+screenshotname+".png";
			FileHandler.copy(src, new File(destination));
			
			return destination;
			
		
		
	} 
		}

