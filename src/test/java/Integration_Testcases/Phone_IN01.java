package Integration_Testcases;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_BaseUtility.BaseClass;
import Generic_FileUtility.ExcelUtility;
import Generic_WebDriverUtility.WebDriverUtility;
import ObjectRepository_Utility.CartPage;
import ObjectRepository_Utility.MessagePage;
import ObjectRepository_Utility.PhonePage;
import ObjectRepository_Utility.ProductDescriptionPage;

public class Phone_IN01 extends BaseClass{
	@Test
	public void phoneIn() throws Throwable {
		
		//Excel Object creation
		ExcelUtility elib = new ExcelUtility();
		

		/*
		 * FileInputStream fis = new FileInputStream(
		 * "C:\\Users\\Win10\\eclipse-workspace\\DemoBlaze\\BlazeCommonData\\CommonData.properties"
		 * ); Properties pobj = new Properties(); pobj.load(fis); String BROWSER =
		 * pobj.getProperty("browser"); String URL = pobj.getProperty("url"); String
		 * USERNAME = pobj.getProperty("username"); String PASSWORD =
		 * pobj.getProperty("password");
		 */

		/*
		 * WebDriver driver = null; if (BROWSER.equals("chrome")) { driver = new
		 * ChromeDriver(); } else if (BROWSER.equals("firefox")) { driver = new
		 * FirefoxDriver(); } else { driver = new ChromeDriver(); }
		 */

		 driver.manage().window().maximize();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.get(URL);

		/*
		 * LoginPage lp = new LoginPage(driver); //lp.login(null, null);
		 * lp.getLoginLink().click(); lp.getUserEdt().sendKeys(USERNAME);
		 * lp.getPasswordEdt().sendKeys(PASSWORD); lp.getLoginBtn().click();
		 */
		
      //Navigate to phone module 
		PhonePage pp = new PhonePage(driver);
		Thread.sleep(3000);
		pp.getPhone1().click();
		
      //Click on CartButton
		ProductDescriptionPage pdp = new ProductDescriptionPage(driver);
		Thread.sleep(3000);
		pdp.getCartBtn().click();
		Thread.sleep(2000);
		
		//Click on ok Button
		WebDriverUtility wd = new WebDriverUtility();
		wd.switchtoAlertAndAccept(driver);

		/*
		 * Alert alertpopup = driver.switchTo().alert();
		 * System.out.println(alertpopup.getText()); alertpopup.accept();
		 */
		
		//Click on cartlink
		CartPage cp = new CartPage(driver);
		cp.getCartLink().click();

		MessagePage mps = new MessagePage(driver);
	    Assert.assertEquals("PRODUCT STORE", mps.getHomepagevalidate().getText());
	}

}
