package System_TeestCases;

import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_BaseUtility.BaseClass;
import Generic_FileUtility.ExcelUtility;
import Generic_FileUtility.FileUtility;
import Generic_FileUtility.JsonUtility;
import ObjectRepository_Utility.CartPage;
import ObjectRepository_Utility.LaptopPage;
import ObjectRepository_Utility.MessagePage;
import ObjectRepository_Utility.PlaceOrderPage;

public class LaptopModule extends BaseClass {
	@Test
	public void laptopModule() throws Throwable {
		// Create object of ExcelUtility
		
		driver.manage().window().maximize();

		ExcelUtility elib = new ExcelUtility();
		JsonUtility jlib = new JsonUtility();
		FileUtility flib = new FileUtility();

		String laptop = elib.getDataFromExcel("laptop", 1, 2).toString();
		System.out.println(laptop);
		String name = elib.getDataFromExcel("laptop", 1, 3).toString();
		System.out.println(name);
		String country = elib.getDataFromExcel("laptop", 1, 4).toString();
		System.out.println(country);
		String city = elib.getDataFromExcel("laptop", 1, 5).toString();
		System.out.println(city);
		String creditcard = elib.getDataFromExcel("laptop", 1, 6).toString();
		System.out.println(creditcard);
		String month = elib.getDataFromExcel("laptop", 1, 7).toString();
		System.out.println(month);
		String year = elib.getDataFromExcel("laptop", 1, 8).toString();
		System.out.println(year);

		/*
		 * FileInputStream fis = new FileInputStream(
		 * "C:\\Users\\Win10\\eclipse-workspace\\DemoBlaze\\BlazeCommonData\\CommonData.properties"
		 * ); Properties pobj = new Properties(); pobj.load(fis); String BROWSER =
		 * pobj.getProperty("browser"); String URL = pobj.getProperty("url"); String
		 * USERNAME = pobj.getProperty("username"); String PASSWORD =
		 * pobj.getProperty("password");
		 */

//		WebDriver driver = null;
//		if (BROWSER.equals("chrome")) {
//			driver = new ChromeDriver();
//		} else if (BROWSER.equals("firefox")) {
//			driver = new FirefoxDriver();
//		} else {
//			driver = new ChromeDriver();
//		}

	//	driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.get(URL);

		/*
		 * LoginPage lp = new LoginPage(driver); lp.getLoginLink().click();
		 * lp.getUserEdt().sendKeys(USERNAME); lp.getPasswordEdt().sendKeys(PASSWORD);
		 * lp.getLoginBtn().click();
		 */
		// HomePage hp = new HomePage(driver);
		// hp.getLaptopLink().click();

		// Navigate to Laptop module
		LaptopPage lps = new LaptopPage(driver);
		Thread.sleep(4000);
		lps.getLaptop1().click();

		// Navigate to cartpage
		CartPage cp = new CartPage(driver);
		cp.getCartLink().click();
		cp.getPlaceorderBtn().click();

		// Enter All detailes in PlaceOrder page
		PlaceOrderPage pop = new PlaceOrderPage(driver);
		pop.getNameTxtField().sendKeys(name);
		pop.getCountrTxtField().sendKeys(country);
		pop.getCityTextField().sendKeys(city);
		pop.getCartTextField().sendKeys(creditcard);
		pop.getMonthTextField().sendKeys(month);
		pop.getYearTextField().sendKeys(year);

		pop.getPurchaseBtn().click();
		pop.getCloseBtn().click();

		// validation
		MessagePage mps = new MessagePage(driver);
		Assert.assertEquals("Thank you for your purchase!", mps.getMessageValidate().getText());

	}

}
