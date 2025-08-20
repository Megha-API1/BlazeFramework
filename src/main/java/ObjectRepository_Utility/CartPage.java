package ObjectRepository_Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
	@FindBy(xpath="//a[text()='Cart']")
	private WebElement cartLink;
	
	@FindBy(xpath ="//button[text()='Place Order']")
	private WebElement placeorderBtn;
	
	@FindBy(xpath ="//a[text()='Delete']")
	private WebElement deleteLink;
	
	
	public WebElement getCartLink() {
		return cartLink;
	}


	public WebElement getPlaceorderBtn() {
		return placeorderBtn;
	}


	public WebElement getDeleteLink() {
		return deleteLink;
	}
}


