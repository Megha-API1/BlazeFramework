package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Log in']")
	private WebElement loginLink;

	@FindBy(id = "loginusername")
	private WebElement userEdt;

	@FindBy(id = "loginpassword")
	private WebElement passwordEdt;

	@FindBy(xpath = "//button[text()='Log in']")
	private WebElement loginBtn;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getUserEdt() {
		return userEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	

	public WebElement getLoginLink() {
		return loginLink;
	}
	
	public void logintoApplication(String name,String password) throws InterruptedException {
		getLoginLink().click();
		Thread.sleep(3000);
		userEdt.sendKeys(name);
		passwordEdt.sendKeys(password);
		loginBtn.click();
	}

}
