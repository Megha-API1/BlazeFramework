package Smoke_Testcases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_BaseUtility.BaseClass;
import Generic_FileUtility.ExcelUtility;
import ObjectRepository_Utility.MessagePage;

public class Verify_Homepages extends BaseClass {
	@Test
	public void homepage_Verify() throws Throwable {
		ExcelUtility elib = new ExcelUtility();
		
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
		
        MessagePage mps = new MessagePage(driver);
        Assert.assertEquals("PRODUCT STORE", mps.getHomepagevalidate().getText());
		
		//MessagePage mps = new MessagePage(driver);
	//	Assert.assertEquals("ThaDSDFFnk you for your purchase!", mps.getMessageValidate().getText());

		//driver.quit();

	}

}
