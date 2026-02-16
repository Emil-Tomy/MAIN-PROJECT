package BASE;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BASE {

	public WebDriver driver;
	String url ="https://glitzindia.in/";
	
	ExtentHtmlReporter report;
	protected ExtentTest test;
	protected ExtentReports extent;
	
	@BeforeTest
	public void start() {
		
		report = new ExtentHtmlReporter("./Extent_Report/Myreport.html");
		report.config().setDocumentTitle("Automation Testing");
		report.config().setReportName("Funtional Testing");
		report.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(report);
		
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("OS", "Window");
		extent.setSystemInfo("Testername", "Emil");
		extent.setSystemInfo("Browser", "Chrome");
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		
  }
	
	@AfterMethod
	public void browserclose(ITestResult result) {
		
		if(result.getStatus()==ITestResult.FAILURE)
	{
		test.log(Status.FAIL, "Test case failed"+result.getName());
		test.log(Status.FAIL, "Test case failed"+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SKIP)
	{
		test.log(Status.SKIP, "Test case skipped"+result.getName());
		test.log(Status.SKIP, "Test case skipped"+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SUCCESS)
	{
		test.log(Status.PASS, "Test case passed"+result.getName());
	}
	}
		
	@AfterTest
	public void end() {
	
	    extent.flush();
		driver.quit();
		
	}
}



