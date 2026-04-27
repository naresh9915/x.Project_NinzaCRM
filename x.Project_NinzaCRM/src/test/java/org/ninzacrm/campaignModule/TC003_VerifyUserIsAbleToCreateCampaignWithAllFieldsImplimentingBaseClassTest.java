package org.ninzacrm.campaignModule;

import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.ninzacrm.objectrepositry.CampaignPage;
import org.ninzacrm.objectrepositry.CreateCampaignPage;
import org.ninzacrm.objectrepositry.DashBoardPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC003_VerifyUserIsAbleToCreateCampaignWithAllFieldsImplimentingBaseClassTest extends BaseClass {
	

		@Test
		public void tc002_VerifyUserIsAbleToCreateCampaignWithAllFields() throws IOException, InterruptedException {
			
			Reporter.log("@test-Test Case and Validation",true);
			
			//read data from java utility file
			String RANDOMDATA = jutil.toGenerateRandomData();
			
			//read data from external resource file
			String CAMPAIGNNAME = futil.readDataFromExcelFile("Sheet1",5,0)+RANDOMDATA;
			String CAMPAIGNSTATUS = futil.readDataFromExcelFile("Sheet1",5,1);
			String TARGETSIZE = futil.readDataFromExcelFile("Sheet1",5,2);
			String EXPECTEDCLOSEDATE = futil.readDataFromExcelFile("Sheet1",5,3);
			String TARGETAUDIANCE = futil.readDataFromExcelFile("Sheet1",5,4);
			String DESCRIPTION = futil.readDataFromExcelFile("Sheet1",5,5);
			
			
			//VerifyUserIsAbleToCreateCampaignWithMandatoryFields-Test Script
			DashBoardPage dashboardpage= new DashBoardPage(driver);
			dashboardpage.getCampaignsLink().click();
			
			//to click  campaign button
			CampaignPage campaignpage=new CampaignPage(driver);
			campaignpage.getCreateCampaignButton().click();
			
			//to create campaign page
			CreateCampaignPage createcampaign = new CreateCampaignPage(driver);
			
			createcampaign.withAllFields(CAMPAIGNNAME, CAMPAIGNNAME, TARGETSIZE, CAMPAIGNNAME, TARGETSIZE, TARGETSIZE);
			
			String EXPECTEDRESULT = "Campaign "+CAMPAIGNNAME+" Successfully Added";
			
			Thread.sleep(500);
			WebElement closeIcon = createcampaign.getToastMessageCloseIcon();
			wutil.tomoveToElement(driver, closeIcon);
			
			WebElement TOASTMESSAGE = createcampaign.getTossMessage();
			String ACTUALRESULT = TOASTMESSAGE.getText();
			
			Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
			
		}
		
		
	}

