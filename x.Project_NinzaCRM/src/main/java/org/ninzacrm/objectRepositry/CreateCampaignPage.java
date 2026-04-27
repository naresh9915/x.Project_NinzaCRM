package org.ninzacrm.objectRepositry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	//declaration
			@FindBy (xpath = "//input[@name='campaignName']")
			private WebElement CampaignNameTextField;
			
			@FindBy (xpath = "//input[@name='campaignStatus']")
			private WebElement CampaignStatusTextField;
			
			@FindBy (xpath = "//input[@name='targetSize']")
			private WebElement TargetSizeTextField;
			
			@FindBy (xpath = "//input[@name='expectedCloseDate']")
			private WebElement ExpectedCloseDateDatePicker;
			
			@FindBy (xpath = "//input[@name='targetAudience']")
			private WebElement TargerAudianceTextField;
			
			@FindBy (xpath = "//textarea[@name='description']")
			private WebElement DescriptionTextField;
			
			@FindBy (xpath = "//button[normalize-space()='Create Campaign']")
			private WebElement CreatePageButton;
			
			@FindBy (xpath = "//button[contains(text(),'✖︎')]")
			private WebElement ToastMessageCloseIcon;
			
			@FindBy (xpath = "//div[@class='Toastify__toast-body']")
			private WebElement TossMessage;
			
			//initialization
			public  CreateCampaignPage  (WebDriver driver) {
				PageFactory.initElements(driver,this);
			}
			//getters

			public WebElement getCampaignNameTextField() {
				return CampaignNameTextField;
			}

			public WebElement getCampaignStatusTextField() {
				return CampaignStatusTextField;
			}

			public WebElement getTargetSizeTextField() {
				return TargetSizeTextField;
			}

			public WebElement getExpectedCloseDateDatePicker() {
				return ExpectedCloseDateDatePicker;
			}

			public WebElement getTargerAudianceTextField() {
				return TargerAudianceTextField;
			}

			public WebElement getDescriptionTextField() {
				return DescriptionTextField;
			}

			public WebElement getCreatePageButton() {
				return CreatePageButton;
			}
			
			public WebElement getToastMessageCloseIcon() {
				return ToastMessageCloseIcon;
			}
			
			public WebElement getTossMessage() {
				return TossMessage;
			}
			
			//
			
			public void withMandatoryFields(String CampaignName,String TargetSize ) throws InterruptedException {
				CampaignNameTextField.sendKeys(CampaignName);
				
				//hard wait
				//Thread.sleep(4000);
				
				TargetSizeTextField.sendKeys(TargetSize);
				CreatePageButton.click();
				
			}
			
			public void withAllFields(String CampaignName,String CampaignStatus,String TargetSize,
					String ExpectedCloseDate,String TargetAudiance,String Descripton) {
			CampaignNameTextField.sendKeys(CampaignName);
			CampaignStatusTextField.sendKeys(CampaignStatus);
			TargetSizeTextField.sendKeys(TargetSize);
			ExpectedCloseDateDatePicker.sendKeys(ExpectedCloseDate);
			TargerAudianceTextField.sendKeys(TargetAudiance);
			DescriptionTextField.sendKeys(Descripton);
			CreatePageButton.click();
				
				
				
			}
			
			
}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			

