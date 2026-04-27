package org.ninzacrm.objectrepositry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	// declaration
	@FindBy(xpath = "//input[@id='username']")
	private WebElement UsernameTextField;

	@FindBy(xpath = "//input[@id='inputPassword']")
	private WebElement PasswordTextField;

	@FindBy(xpath = "//button[normalize-space()='Sign In']")
	private WebElement SigninButton;

	// initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// getters
	public WebElement getUsernameTextField() {
		return UsernameTextField;
	}

	public WebElement getUserPasswordTextField() {
		return PasswordTextField;
	}

	public WebElement getSigninButton() {
		return SigninButton;
	}
	
	//methods for scenarios
	public void login(String username,String password) {
		
		UsernameTextField.sendKeys(username);
		PasswordTextField.sendKeys(password);
		SigninButton.click();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
