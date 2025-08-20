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
import ObjectRepository_Utility.LogoutPage;
import ObjectRepository_Utility.MessagePage;
import ObjectRepository_Utility.PhonePage;
import ObjectRepository_Utility.ProductDescriptionPage;

public class PhoneLogout extends BaseClass {
	@Test
	public void phonelogout() throws Throwable {
		//Create Object of ExcelUtility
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

		System.out.println(phone);

		/*
		 * FileInputStream fis = new FileInputStream(
		 * "C:\\Users\\Win10\\eclipse-workspace\\DemoBlaze\\BlazeCommonData\\CommonData.properties"
		 * ); Properties pobj = new Properties(); pobj.load(fis); String BROWSER =
		 * pobj.getProperty("browser"); String URL = pobj.getProperty("url"); String
		 * USERNAME = pobj.getProperty("username"); String PASSWORD =
		 * pobj.getProperty("password");
		 */
		// WebDriver driver = null;
		// if (BROWSER.equals("chrome")) {
		// driver = new ChromeDriver();
		// } else if (BROWSER.equals("firefox")) {
		// driver = new FirefoxDriver();
		// } else {
		// driver = new ChromeDriver();
		// }

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get(URL);	
//		
//		LoginPage lp = new LoginPage(driver);
//		lp.getLoginLink().click();
//		lp.getUserEdt().sendKeys(USERNAME);
//		lp.getPasswordEdt().sendKeys(PASSWORD);
//		lp.getLoginBtn().click();
      
		//Navigate to Phone Module 
		PhonePage pp = new PhonePage(driver);
		Actions action = new Actions(driver);
		//action.scrollByAmount(0, 1000).perform();
		// driver.findElement(By.xpath("//a[text()='Nexus 6']")).click();
		Thread.sleep(3000);
		// driver.findElement(By.xpath("//a[text()='Nexus 6']")).click();
		pp.getPhone1().click();
  
		//Click on Cart Button
		ProductDescriptionPage pdp = new ProductDescriptionPage(driver);
		Thread.sleep(3000);
		pdp.getCartBtn().click();
		Thread.sleep(2000);
		WebDriverUtility wb = new WebDriverUtility();
		wb.switchtoAlertAndAccept(driver);
 
		//Click on Deletelink 
		CartPage cp = new CartPage(driver);
		cp.getCartLink().click();
		Thread.sleep(3000);
		cp.getDeleteLink().click();
		// cp.getPlaceorderBtn().click();

		// PlaceOrderPage pop = new PlaceOrderPage(driver);
		// pop.getCloseBtn().click();

		LogoutPage lo = new LogoutPage(driver);
		lo.getLogoutLink().click();

		// MessagePage mps =new MessagePage(driver);

		// Assert.assertEquals("Thank you for your
		// purchase!",mps.getMessageValidate().getText());
		//driver.quit();
		
		MessagePage mps = new MessagePage(driver);
	    Assert.assertEquals("PRODUCT STORE", mps.getHomepagevalidate().getText());
	}

}
