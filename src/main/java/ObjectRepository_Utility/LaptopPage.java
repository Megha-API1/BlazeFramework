package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LaptopPage {
	WebDriver driver;

	public LaptopPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//a[text()='Sony vaio i5']")
	private WebElement laptop1;

	public WebElement getLaptop1() {
		return laptop1;
	}

}
