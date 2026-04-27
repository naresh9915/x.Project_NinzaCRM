package org.ninzacrm.genericutility;

import java.io.File;
import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ListnerUtility implements ITestListener,ISuiteListener {
	ExtentReports report;
	ExtentTest test;
	
	
	@Override
	public void onStart(ISuite suite) {
		Reporter.log("onStart",true);
		 //step 1:create object for ExtentSparkReportor class and pass the file path
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/ReportFile.html");
		//Step 2:create object for extent reports
		report = new ExtentReports();
		//Step 3:attach spark to report
		report.attachReporter(spark);
		//Step 4:create test and store in local variable of return type ExtentTest
		test = report.createTest("Sample Report");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("onTestSuccess",true);
		//Step 5:log message
				test.log(Status.PASS,"test case pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("onTestFailure",true);

	
		//Type cast TakesScreenshot interface into sdriver reference
		TakesScreenshot ts= (TakesScreenshot) BaseClass.sdriver;
		//capture screenshot
		File temp = ts.getScreenshotAs(OutputType.FILE);
		//create a destination file
		File dest = new File("./errorShots/image.png");
		// copy temp into dest
		try {
			FileHandler.copy(temp, dest);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		//Step 5:log message
		test.log(Status.FAIL,"test case fail");
	
	
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("onTestSkipped",true);
		test.log(Status.SKIP,"test case skipped");
	}

	

	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("onFinish",true);
		//step 6:save the report
				report.flush();
	}
}