package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	WebDriver driver;
	public LogoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
	@FindBy(xpath ="//a[text()='Log out']")
	private WebElement logoutLink;
	
	
	public WebElement getLogoutLink() {
		return logoutLink;
	}
	
	/*
	 * public void logoutToApplication() throws Throwable { Thread.sleep(3000);
	 * logoutLink.click(); }
	 */
}
