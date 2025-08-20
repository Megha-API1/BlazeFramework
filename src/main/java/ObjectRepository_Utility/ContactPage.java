package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	WebDriver driver;
	public ContactPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Contact']")
	private WebElement contactLink;
	
	@FindBy(id="recipient-email")
	private WebElement contactEmail;
	
	@FindBy(id="recipient-name")
	private WebElement contactName;
	
	@FindBy(id="message-text")
	private WebElement messageEdt;
	
	@FindBy(xpath="//button[text()='Send message']")
	private WebElement sendmsgBtn;
	
	
	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getContactEmail() {
		return contactEmail;
	}

	public WebElement getContactName() {
		return contactName;
	}

	public WebElement getMessageEdt() {
		return messageEdt;
	}

	public WebElement getSendmsgBtn() {
		return sendmsgBtn;
	}
	

}
