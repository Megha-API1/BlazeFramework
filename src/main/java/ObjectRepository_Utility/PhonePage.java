package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PhonePage {
	WebDriver driver;

	public PhonePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Nexus 6']")
	private WebElement phone1;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getPhone1() {
		return phone1;
	}

	public void phones(String name) {
		phone1.sendKeys(name);
		phone1.click();
	}

}
