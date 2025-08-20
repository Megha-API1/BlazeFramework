package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText="Contact")
	private WebElement contactLink;
	
	@FindBy(linkText="About us")
	private WebElement aboutusLink;
	
	@FindBy(linkText="Cart")
	private WebElement CartLink;
	
	@FindBy(linkText="Log in")
	private WebElement loginLink;
	
	@FindBy(linkText="Sign up")
	private WebElement signupLink;
	
	@FindBy(linkText="Phones")
	private WebElement phoneLink;
	
	@FindBy(linkText="Laptops")
	private WebElement laptopLink;
	
	@FindBy(linkText="Monitors")
	private WebElement monitorLink;
	
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getAboutusLink() {
		return aboutusLink;
	}

	public WebElement getCartLink() {
		return CartLink;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}

	public WebElement getSignupLink() {
		return signupLink;
	}

	public WebElement getPhoneLink() {
		return phoneLink;
	}

	public WebElement getLaptopLink() {
		return laptopLink;
	}

	public WebElement getMonitorLink() {
		return monitorLink;
	}
	

}
