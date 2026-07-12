package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.activation.DataSource;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReport;
	public ExtentReports extent;
	public ExtentTest test;
	public String reportName;
	
//	@Override
	public void onStart(ITestContext testContext) {
		String timestamp = new SimpleDateFormat("yyyy-MM-DD-HH-mm-ss").format(new Date());
		reportName = "Test-Report-" +timestamp + ".html";
		sparkReport =  new ExtentSparkReporter(".\\reports\\"+reportName);
		sparkReport.config().setDocumentTitle("Rest Assured Automation Report");
		sparkReport.config().setReportName("Pet Store User API");
		sparkReport.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReport);
		extent.setSystemInfo("Application", "Pet Store User API");
		extent.setSystemInfo("username", System.getProperty("user.name"));
		extent.setSystemInfo("user", "souvik");
		
		//sendEmail(img, "Test has started\n");
		
	}
//	@Override
	public void onTestSuccess(ITestResult testResult) {
		test=extent.createTest(testResult.getTestClass().getName());
		test.assignCategory(testResult.getMethod().getGroups());
		test.createNode(testResult.getName());
		test.log(Status.PASS, testResult.getName()+" got successfully passed");
		
	}
//	@Override
	public void onTestFaliure(ITestResult result) {
		test=extent.createTest(result.getName());
		test.createNode(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName()+" got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
	}
//	@Override
	public void onTestSkip(ITestResult result) {
		test= extent.createTest(result.getName());
		test.createNode(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+" got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}
	//@Override
	public void onFinish(ITestContext testContext) {
		extent.flush();
		try {
	        Desktop.getDesktop().browse(new File(System.getProperty("user.dir")+"/reports/" + reportName).toURI());
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	}


}
