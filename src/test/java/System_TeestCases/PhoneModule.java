package System_TeestCases;

import java.time.Duration;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_BaseUtility.BaseClass;
import Generic_FileUtility.ExcelUtility;
import Generic_FileUtility.FileUtility;
import Generic_FileUtility.JsonUtility;
import Generic_WebDriverUtility.WebDriverUtility;
import ObjectRepository_Utility.CartPage;
import ObjectRepository_Utility.MessagePage;
import ObjectRepository_Utility.PhonePage;
import ObjectRepository_Utility.PlaceOrderPage;
import ObjectRepository_Utility.ProductDescriptionPage;

public class PhoneModule extends BaseClass {

	@Test
	public void phoneModule() throws Throwable {
		// Create object of excelutility
		ExcelUtility elib = new ExcelUtility();
		JsonUtility jlib = new JsonUtility();
		FileUtility flib = new FileUtility();

		String phone = elib.getDataFromExcel("phones", 1, 2).toString();
		String name = elib.getDataFromExcel("phones", 1, 3).toString();
		String country = elib.getDataFromExcel("phones", 1, 4).toString();
		String city = elib.getDataFromExcel("phones", 1, 5).toString();
		String creditcard = elib.getDataFromExcel("phones", 1, 6).toString();
		String month = elib.getDataFromExcel("phones", 1, 7).toString();
		String year = elib.getDataFromExcel("phones", 1, 8).toString();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.get(URL);

		/*
		 * LoginPage lp = new LoginPage(driver); lp.getLoginLink().click();
		 * lp.getUserEdt().sendKeys(USERNAME); lp.getPasswordEdt().sendKeys(PASSWORD);
		 * lp.getLoginBtn().click();
		 */

		// Navigate to phonemodule
		PhonePage pp = new PhonePage(driver);
		Actions action = new Actions(driver);
		action.scrollByAmount(0, 1000).perform();
		Thread.sleep(3000);
		pp.getPhone1().click();

		// click on cartbutton
		ProductDescriptionPage pdp = new ProductDescriptionPage(driver);
		pdp.getCartBtn().click();
		Thread.sleep(2000);

		// click on ok button
		WebDriverUtility wd = new WebDriverUtility();
		wd.switchtoAlertAndAccept(driver);

		// Alert alertpopup = driver.switchTo().alert();
		// System.out.println(alertpopup.getText());
		// alertpopup.accept();

		CartPage cp = new CartPage(driver);
		cp.getCartLink().click();
		cp.getPlaceorderBtn().click();

		// Enter all detailes in placeorder page
		PlaceOrderPage pop = new PlaceOrderPage(driver);
		pop.getNameTxtField().sendKeys(name);
		pop.getCountrTxtField().sendKeys(country);
		pop.getCityTextField().sendKeys(city);
		pop.getCartTextField().sendKeys(creditcard);
		pop.getMonthTextField().sendKeys(month);
		pop.getYearTextField().sendKeys(year);

		pop.getPurchaseBtn().click();

		MessagePage mps = new MessagePage(driver);
		Assert.assertEquals("Thank you for your purchase!", mps.getMessageValidate().getText());

		//driver.quit();

	}

}
