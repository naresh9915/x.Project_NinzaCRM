package org.ninzacrm.objectRepositry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
	//declaration
	@FindBy (xpath = "//a[normalize-space()='Dashboard']")
	private WebElement DashboardLink;
	
	@FindBy (xpath = "//a[text()='Campaigns']")
	private WebElement CampaignsLink;
	
	@FindBy (xpath = "//a[normalize-space()='Contacts']")
	private WebElement ContactsLink;
	
	@FindBy (xpath = "//div[@id='navbarNav']")
	private WebElement LeadsLink;
	
	@FindBy (xpath = "//a[normalize-space()='Opportunities']")
	private WebElement OpportunitesLink;
	
	@FindBy (xpath = "//a[normalize-space()='Products']")
	private WebElement ProductsLink;
	
	@FindBy (xpath = "//a[normalize-space()='Quotes']")
	private WebElement QuotessLink;
	
	@FindBy (xpath = "//a[normalize-space()='Purchase Order']")
	private WebElement PurchaseOrdersLink;
	
	@FindBy (xpath = "//a[normalize-space()='Sales Order']")
	private WebElement SalesOrdersLink;
	
	@FindBy (xpath = "//a[normalize-space()='Invoice']")
	private WebElement InvoicesLink;
	
	@FindBy (xpath = "//div[@class='user-icon']//*[name()='svg']//*[name()='path' and contains(@fill,'currentCol')]")
	private WebElement ProfileButton;
	
	@FindBy (xpath = "//div[@class='dropdown-item logout']")
	private WebElement LogOutLink;
	
	@FindBy (xpath = "//button[contains(text(),'✖︎')]")
	private WebElement ToastMessageCloseIcon;
	
	//initialization
	public DashBoardPage   (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	//getters

	public WebElement getDashboardLink() {
		return DashboardLink;
	}

	public WebElement getCampaignsLink() {
		return CampaignsLink;
	}

	public WebElement getContactsLink() {
		return ContactsLink;
	}

	public WebElement getLeadsLink() {
		return LeadsLink;
	}

	public WebElement getOpportunitesLink() {
		return OpportunitesLink;
	}

	public WebElement getProductsLink() {
		return ProductsLink;
	}

	public WebElement getQuotessLink() {
		return QuotessLink;
	}

	public WebElement getPurchaseOrdersLink() {
		return PurchaseOrdersLink;
	}

	public WebElement getSalesOrdersLink() {
		return SalesOrdersLink;
	}

	public WebElement getInvoicesLink() {
		return InvoicesLink;
	}

	public WebElement getProfileButton() {
		return ProfileButton;
	}

	public WebElement getLogOutLink() {
		return LogOutLink;
	}
	
	public WebElement  getToastMessageCloseIcon() {
		return ToastMessageCloseIcon;
		
	}
	
	public void logout() {
		ProfileButton.click();
		LogOutLink.click();
	}
	
	
	
	
	
	
	
	
	
}
