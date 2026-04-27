package org.ninzacrm.objectRepositry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {
	//declaration
		@FindBy (xpath = "//select[@class='form-control']")
		private WebElement CampaignIdDropDown;
		
		@FindBy (xpath = "//input[@placeholder='Search by Campaign Id']")
		private WebElement CampaignIdSearchTextField;
		
		@FindBy (xpath = "//span[normalize-space()='Create Campaign']")
		private WebElement CreateCampaignButton;
		//initialization
		public CampaignPage   (WebDriver driver) {
			PageFactory.initElements(driver,this);
		}
		//getters
		public WebElement getCampaignIdDropDown() {
			return CampaignIdDropDown;
		}
		public WebElement getCampaignIdSearchTextField() {
			return CampaignIdSearchTextField;
		}
		public WebElement getCreateCampaignButton() {
			return CreateCampaignButton;
		}
		
		
		
}
