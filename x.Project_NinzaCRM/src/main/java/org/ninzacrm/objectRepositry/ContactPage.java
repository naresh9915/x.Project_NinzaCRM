package org.ninzacrm.objectRepositry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	//declaration
	@FindBy (xpath = "//select[@class='form-control']")
	private WebElement SearchByContactIdDropDown;
	
	@FindBy (xpath = "//input[@placeholder='Search by Contact Id']")
	private WebElement SearchByContactIdTextField;
	
	
	@FindBy (xpath = "//span[normalize-space()='Create Contact']")
	private WebElement CreateContactButton;
	
	//initialization
	public  ContactPage  (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	//getters

	public WebElement getSearchByContactIdDropDown() {
		return SearchByContactIdDropDown;
	}

	public WebElement getSearchByContactIdTextField() {
		return SearchByContactIdTextField;
	}

	public WebElement getCreateContactButton() {
		return CreateContactButton;
	}
	
	
	
	
}
