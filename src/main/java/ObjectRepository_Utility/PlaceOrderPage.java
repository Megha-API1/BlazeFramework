package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PlaceOrderPage {
	WebDriver driver;
	public PlaceOrderPage (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
	@FindBy(id="name")
	private WebElement nameTxtField;
	
	@FindBy(id="country")
	private WebElement countrTxtField;
	
	@FindBy(id="city")
	private WebElement cityTextField;
	
	@FindBy(id="card")
	private WebElement cartTextField;
	
	@FindBy(id="month")
	private WebElement monthTextField;
	
	@FindBy(id="year")
	private WebElement yearTextField;
	
	@FindBy(xpath="//button[text()='Purchase']")
	private WebElement purchaseBtn;
	
	@FindBy(xpath="(//button[@class='btn btn-secondary'])[3]")
	private WebElement closeBtn;
	
	public WebElement getNameTxtField() {
		return nameTxtField;
	}

	public WebElement getCountrTxtField() {
		return countrTxtField;
	}

	public WebElement getCityTextField() {
		return cityTextField;
	}

	public WebElement getCartTextField() {
		return cartTextField;
	}

	public WebElement getMonthTextField() {
		return monthTextField;
	}

	public WebElement getYearTextField() {
		return yearTextField;
	}

	public WebElement getPurchaseBtn() {
		return purchaseBtn;
	}
	
	public void orderpurchare(String name ,String country, String city,String creaditcard,String month,
			String  year) {
		nameTxtField.sendKeys(name);
		countrTxtField.sendKeys(country);
		cityTextField.sendKeys(city);
		cartTextField.sendKeys(creaditcard);
		monthTextField.sendKeys(month);
		yearTextField.sendKeys(year);
		purchaseBtn.click();
		
		
		
		
	}

	public WebElement getCloseBtn() {
		return closeBtn;
	}

}
