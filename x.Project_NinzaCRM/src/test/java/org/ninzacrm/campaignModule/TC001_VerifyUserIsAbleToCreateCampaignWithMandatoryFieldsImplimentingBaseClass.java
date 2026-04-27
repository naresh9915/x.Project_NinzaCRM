package org.ninzacrm.campaignModule;

import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.ninzacrm.objectRepositry.CampaignPage;
import org.ninzacrm.objectRepositry.CreateCampaignPage;
import org.ninzacrm.objectRepositry.DashBoardPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;




@Listeners(org.ninzacrm.genericutility.ListnerUtility.class)
public class TC001_VerifyUserIsAbleToCreateCampaignWithMandatoryFieldsImplimentingBaseClass extends BaseClass{

	@Test
	public void test() throws IOException, InterruptedException {
		
		Reporter.log("@test-Test Case and Validation",true);
		
		//read data from java utility file
		String RANDOMDATA = jutil.toGenerateRandomData();
		
		//read data from external resource file
		String CAMPAIGNNAME = futil.readDataFromExcelFile("Sheet1",4,0)+RANDOMDATA;
		String TARGETSIZE = futil.readDataFromExcelFile("Sheet1",4,2);
		
		//VerifyUserIsAbleToCreateCampaignWithMandatoryFields-Test Script
		DashBoardPage dashboardpage= new DashBoardPage(driver);
		dashboardpage.getCampaignsLink().click();
		
		//to click  campaign button
		CampaignPage campaignpage=new CampaignPage(driver);
		campaignpage.getCreateCampaignButton().click();
		
		//to create campaign page
		CreateCampaignPage createcampaign = new CreateCampaignPage(driver);
		
		createcampaign.withMandatoryFields(CAMPAIGNNAME, TARGETSIZE);
		
		String EXPECTEDRESULT = "Campaign "+CAMPAIGNNAME+" Successfully Added";
		
		Thread.sleep(1000);
		WebElement closeIcon = createcampaign.getToastMessageCloseIcon();
		wutil.tomoveToElement(driver, closeIcon);
		Thread.sleep(1000);
		WebElement TOASTMESSAGE = createcampaign.getTossMessage();
		String ACTUALRESULT = TOASTMESSAGE.getText();
		
		Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
		
	}	
}