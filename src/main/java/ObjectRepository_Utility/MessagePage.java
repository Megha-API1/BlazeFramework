package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MessagePage {
	
	WebDriver driver;
	public MessagePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h2[text()='Thank you for your purchase!']")
	private WebElement messageValidate;
	
	
	public WebElement getMessageValidate() {
		return messageValidate;
	}
	@FindBy(xpath="//a[@class='navbar-brand']")
	private WebElement homepagevalidate;
	
	
	public WebElement getHomepagevalidate() {
		return homepagevalidate;
	}
	
	@FindBy(id="more-information")
	private WebElement productverify;
	
	public WebElement getProductverify() {
		return productverify;
	}

}
