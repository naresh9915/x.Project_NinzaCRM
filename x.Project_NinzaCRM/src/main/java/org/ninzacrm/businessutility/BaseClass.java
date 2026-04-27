package org.ninzacrm.businessutility;

import java.io.IOException;
import java.time.Duration;

import org.ninzacrm.genericutility.FileUtility;
import org.ninzacrm.genericutility.JavaUtility;
import org.ninzacrm.genericutility.WebDriverUtility;
import org.ninzacrm.objectRepositry.CampaignPage;
import org.ninzacrm.objectRepositry.ContactPage;
import org.ninzacrm.objectRepositry.CreateCampaignPage;
import org.ninzacrm.objectRepositry.CreateContactPage;
import org.ninzacrm.objectRepositry.DashBoardPage;
import org.ninzacrm.objectRepositry.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;


public class BaseClass {
	
	
		public WebDriver driver = null;
		public static WebDriver sdriver=null;
		//create object for generic utility classes
		public JavaUtility jutil=new JavaUtility();
		
		public WebDriverUtility wutil=new WebDriverUtility();
		
		public FileUtility futil=new FileUtility();
		
		
		public DashBoardPage dashboardpage;
		public CampaignPage campaignpage;
		public ContactPage contactpage;
		public CreateCampaignPage createcampaignpage;
		public CreateContactPage createcontactpage;
		public LoginPage loginpage;
		
		@BeforeMethod
		public void beforemethod() throws IOException, InterruptedException {
			Reporter.log("@beforemethod-Login to application",true);
			
			String USERNAME = futil.readDataFromPropertiesFile("username");
			
			String PASSWORD = futil.readDataFromPropertiesFile("password");
			
			//Login
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(USERNAME, PASSWORD);
		}
		
		@AfterMethod
		public void aftermethod() throws InterruptedException {
			Reporter.log("@aftermethod-logout from application",true);
			
			dashboardpage= new DashBoardPage(driver);
			dashboardpage.getToastMessageCloseIcon().click();

			Thread.sleep(500);
			
			wutil.tomoveToElement(driver, dashboardpage.getProfileButton());
			dashboardpage.getLogOutLink().click();
			
		}
		
		@BeforeClass
		public void beforeclass() throws IOException, InterruptedException {
			Reporter.log("@beforeclass -launch browser,maximize,implicit wait,navigate to url",true);
			//read data from external resource file
			String URL = futil.readDataFromPropertiesFile("url");
			//create object for edgeDriver class
			 //driver = new EdgeDriver();
			 String BROWSER = futil.readDataFromPropertiesFile("browser");
			 if(BROWSER.equals("chrome")) {
				 driver=new ChromeDriver();
			 }
			 else if(BROWSER.equals("edge")) {
				 driver=new EdgeDriver();
			 }
			 else if(BROWSER.equals("firefox")) {
				 driver=new FirefoxDriver();
			 }
			 else {
				 Reporter.log("enter valid browser",true);
			 }
			 
			 //assign driver to sdriver
			 sdriver=driver;
			 
			//maximize
				
		     wutil.toMaximize(driver);
		   //implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			Thread.sleep(1000);
			//navigate to url
			driver.get(URL);
			
		}
		
		@AfterClass
		public void afterclass() {
			Reporter.log("@afterclass - close browser",true);
			//close
			driver.quit();
		}
		
		@BeforeTest
		public void beforetest() {
			Reporter.log("@beforetest - starting reports",true);
			Reporter.log("starts  report",true);
		}
		@AfterTest
		public void aftertest() {
			Reporter.log("@aftertest - backup reports",true);
			Reporter.log("backup the report",true);
		}
		
		@BeforeSuite
		public void beforesuit() {
			Reporter.log("@beforesuit - establishing database connection",true);
			Reporter.log("establishing database connection",true);
		}
		
		@AfterSuite
		
		public void aftersuit() {
			Reporter.log("@afteresuit - terminating database connection",true);
			Reporter.log("terminate database connection",true);
		}
		
	}
	
