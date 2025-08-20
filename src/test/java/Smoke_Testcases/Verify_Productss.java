package Smoke_Testcases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_BaseUtility.BaseClass;
import Generic_FileUtility.ExcelUtility;
import Generic_FileUtility.FileUtility;
import Generic_FileUtility.JsonUtility;
import ObjectRepository_Utility.LaptopPage;
import ObjectRepository_Utility.MessagePage;

public class Verify_Productss extends BaseClass {
	@Test
	public void homepage_Verify() throws Throwable {
		ExcelUtility elib = new ExcelUtility();
		JsonUtility jlib = new JsonUtility();
		FileUtility flib = new FileUtility();

		/*
		 * FileInputStream fis = new FileInputStream(
		 * "C:\\Users\\Win10\\eclipse-workspace\\DemoBlaze\\BlazeCommonData\\CommonData.properties"
		 * );
		 * 
		 * Properties pobj = new Properties(); pobj.load(fis); String BROWSER =
		 * pobj.getProperty("browser"); String URL = pobj.getProperty("url"); String
		 * USERNAME = pobj.getProperty("username"); String PASSWORD =
		 * pobj.getProperty("password");
		 */

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//driver.get(URL);

		/*
		 * LoginPage lp = new LoginPage(driver); lp.getLoginLink().click();
		 * lp.getUserEdt().sendKeys(USERNAME); lp.getPasswordEdt().sendKeys(PASSWORD);
		 * lp.getLoginBtn().click();
		 */
		
		LaptopPage lps = new LaptopPage(driver);
		//Actions action = new Actions(driver);
		//action.scrollByAmount(0, 1000).perform();
		Thread.sleep(4000);
		lps.getLaptop1().click();
		
		    MessagePage mps = new MessagePage(driver);
		    Assert.assertEquals("PRODUCT STORE", mps.getHomepagevalidate().getText());
	
		
		
		
		

	}

}
