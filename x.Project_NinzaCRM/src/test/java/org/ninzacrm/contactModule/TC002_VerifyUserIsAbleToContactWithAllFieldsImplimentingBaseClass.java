package org.ninzacrm.contactModule;

import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.ninzacrm.genericutility.WebDriverUtility;
import org.ninzacrm.objectRepositry.ContactPage;
import org.ninzacrm.objectRepositry.CreateContactPage;
import org.ninzacrm.objectRepositry.DashBoardPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class TC002_VerifyUserIsAbleToContactWithAllFieldsImplimentingBaseClass extends BaseClass {

	@Test
	public void tc002_VerifyUserIsAbleToContactWithAllFields() throws IOException, InterruptedException {
		
		Reporter.log("@test-Test Case and Validation",true);
		
		 WebDriverUtility wutil=new WebDriverUtility();
		
		//read data from java utility file
		String RANDOMDATA = jutil.toGenerateRandomData();
		String RANDOMNUMBER = jutil.generateRandom10DigitNumber();
		
		//entering the data in contact page component
		String ORGANIZATIONNAME = futil.readDataFromExcelFile("Sheet1",7,0)+RANDOMDATA;
		String TITLE = futil.readDataFromExcelFile("Sheet1",7,1);
		String DEPARTMENT = futil.readDataFromExcelFile("Sheet1",7,2);
		String OFFICEPHONE = futil.readDataFromExcelFile("Sheet1",7,3);
		String CONTACTNAME = futil.readDataFromExcelFile("Sheet1",7,4);
		String MOBILE = futil.readDataFromExcelFile("Sheet1",7,5)+RANDOMNUMBER;
		String EMAIL = futil.readDataFromExcelFile("Sheet1",7,6)+RANDOMDATA+"@gmail.com";
		
		//VerifyUserIsAbleToCreateContactWithAllFields-Test Script
		DashBoardPage dashboardpage= new DashBoardPage(driver);
		dashboardpage.getContactsLink().click();
		
		//to click  contact button
		ContactPage contactPage = new ContactPage(driver);
		contactPage.getCreateContactButton().click();
		
		//to create contact page
		CreateContactPage createContactPage = new CreateContactPage(driver);
		createContactPage.contactWithAllFields(ORGANIZATIONNAME, TITLE, DEPARTMENT, OFFICEPHONE, CONTACTNAME, MOBILE, EMAIL);
		Thread.sleep(1000);
		createContactPage.getCampaignPlusIcon().click();
		//switch window
		Thread.sleep(1000);
		 wutil.toswitchTo(driver, "Select Campaign");
		 Thread.sleep(1000);	
		createContactPage.getSelectaCampaignChildWindow().click();
			
		wutil.toswitchTo(driver, "Ninza CRM");
		
		createContactPage.getCreateContactPageButton().click();
		
		String EXPECTEDRESULT = "Contact "+CONTACTNAME+" Successfully Added";
		System.out.println(EXPECTEDRESULT);
		
		Thread.sleep(1000);
		WebElement closeIcon = createContactPage.getToastMessageCloseIconForContact();
		wutil.tomoveToElement(driver, closeIcon);
		
		WebElement TOASTMESSAGE = createContactPage.getTossMessageForContact();
		String ACTUALRESULT = TOASTMESSAGE.getText();
		System.out.println(ACTUALRESULT);
		
		Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);		
}
}
