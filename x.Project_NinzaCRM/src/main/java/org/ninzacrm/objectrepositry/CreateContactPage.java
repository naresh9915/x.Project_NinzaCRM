package org.ninzacrm.objectrepositry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {
	//declaration
		@FindBy (xpath = "//input[@name='organizationName']")
		private WebElement OrganizationTextField;
		
		@FindBy (xpath = "//input[@name='title']")
		private WebElement TitleTextField;
		
		@FindBy (xpath = "//input[@name='department']")
		private WebElement DepartmentTextField;
		
		@FindBy (xpath = "//input[@name='officePhone']")
		private WebElement OfficePhoneTextField;
		
		@FindBy (xpath = "//input[@name='contactName']")
		private WebElement ContactNameTextField;
		
		@FindBy (xpath = "//input[@name='mobile']")
		private WebElement MobileTextField;
		
		@FindBy (xpath = "//input[@name='email']")
		private WebElement EmailTextField;
		
		@FindBy (xpath = "//div[@class='form-group']//div//button[@type='button']//*[name()='svg']")
		private WebElement CampaignPlusIcon;
		
		@FindBy (xpath = "//button[contains(text(),'✖︎')]")
		private WebElement TossMessageCloseIconForContact;
		
		@FindBy (xpath = "//button[normalize-space()='Create Contact']")
		private WebElement CreateContactPageButton;
		
		@FindBy (xpath = "//div[@class='Toastify__toast-body']")
		private WebElement TossMessageForContact;
		
		@FindBy (xpath = "//tbody/tr[2]/td[7]/button[1]")
		private WebElement SelectaCampaignChildWindow;
		
		//initialization
		public  CreateContactPage  (WebDriver driver) {
			PageFactory.initElements(driver,this);
		}
		//getters

		public WebElement getOrganizationTextField() {
			return OrganizationTextField;
		}

		public WebElement getTitleTextField() {
			return TitleTextField;
		}

		public WebElement getDepartmentTextField() {
			return DepartmentTextField;
		}

		public WebElement getOfficePhoneTextField() {
			return OfficePhoneTextField;
		}

		public WebElement getContactNameTextField() {
			return ContactNameTextField;
		}

		public WebElement getMobileTextField() {
			return MobileTextField;
		}

		public WebElement getEmailTextField() {
			return EmailTextField;
		}

		public WebElement getCampaignPlusIcon() {
			return CampaignPlusIcon;
		}

		public WebElement getCreateContactPageButton() {
			return CreateContactPageButton;
		}
		
		public WebElement getToastMessageCloseIconForContact() {
			return TossMessageCloseIconForContact;
		}
		
		public WebElement getTossMessageForContact() {
			return TossMessageForContact;
		}
		
		
		
		public WebElement getSelectaCampaignChildWindow() {
			return SelectaCampaignChildWindow;
		}
		
		//Method for create contact page for mandatory Fields
		public void contactWithMandatoryFields(String OrganizationName,String Title,String ContactName,
				String Mobile ) {
			OrganizationTextField.sendKeys(OrganizationName);
			TitleTextField.sendKeys(Title);
			ContactNameTextField.sendKeys(ContactName);
			MobileTextField.sendKeys(Mobile);
			//CampaignPlusIcon.click();
//			SelectaCampaignChildWindow.click();
//			CreateContactButton.click();	
		}
		
		//Method for create contact page for All Fields
		public void contactWithAllFields(String OrganizationName,String Title,String Department,
				String OfficePhone,String ContactName,String Mobile,String Email) {
			
			OrganizationTextField.sendKeys(OrganizationName);
			TitleTextField.sendKeys(Title);
			DepartmentTextField.sendKeys(Department);
			OfficePhoneTextField.sendKeys(OfficePhone);
			ContactNameTextField.sendKeys(ContactName);
			MobileTextField.sendKeys(Mobile);
			EmailTextField.sendKeys(Email);
//			CampaignPlusIcon.click();
//			SelectaCampaignChildWindow.click();
//			//CreateContactButton.click();	
			
			
			
		}
		
		
		
		
		
		
		
		
		
}
