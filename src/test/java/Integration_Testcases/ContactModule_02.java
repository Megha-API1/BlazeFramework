package Integration_Testcases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_BaseUtility.BaseClass;
import Generic_FileUtility.ExcelUtility;
import Generic_FileUtility.FileUtility;
import Generic_FileUtility.JsonUtility;
import Generic_WebDriverUtility.WebDriverUtility;
import ObjectRepository_Utility.ContactPage;
import ObjectRepository_Utility.MessagePage;

public class ContactModule_02 extends BaseClass {

	@Test
	public void contactpage() throws Throwable {
      //Object creation
		ExcelUtility elib = new ExcelUtility();
		JsonUtility jlib = new JsonUtility();
		FileUtility flib = new FileUtility();

		String mail = elib.getDataFromExcel("contact", 1, 1).toString();
		String name = elib.getDataFromExcel("contact", 1, 2).toString();
		String msg = elib.getDataFromExcel("contact", 1, 3).toString();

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
		//driver.get(URL);

		//HomePage hp = new HomePage(driver);
		//hp.getLoginLink().click();

		/*
		 * LoginPage lp = new LoginPage(driver); lp.getLoginLink().click();
		 * lp.getUserEdt().sendKeys(USERNAME); lp.getPasswordEdt().sendKeys(PASSWORD);
		 * lp.getLoginBtn().click();
		 */
		
		//Navigate to contact link
		ContactPage cp = new ContactPage(driver);
		Thread.sleep(3000);
		cp.getContactLink().click();
		cp.getContactEmail().sendKeys(mail);
		cp.getContactName().sendKeys(name);
		cp.getMessageEdt().sendKeys(msg);
		cp.getSendmsgBtn().click();
		
		//Click on ok button
		WebDriverUtility wu = new WebDriverUtility();
		wu.switchtoAlertAndAccept(driver);
		
		MessagePage mps = new MessagePage(driver);
	    Assert.assertEquals("PRODUCT STORE", mps.getHomepagevalidate().getText());
		

	

	}

}
