package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signup {
	WebDriver driver;
	public Signup (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//@FindBy()

}
