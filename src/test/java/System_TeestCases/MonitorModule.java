package System_TeestCases;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_BaseUtility.BaseClass;
import Generic_FileUtility.ExcelUtility;
import Generic_FileUtility.FileUtility;
import Generic_FileUtility.JsonUtility;
import ObjectRepository_Utility.CartPage;
import ObjectRepository_Utility.HomePage;
import ObjectRepository_Utility.LoginPage;
import ObjectRepository_Utility.MessagePage;
import ObjectRepository_Utility.MonitorPage;
import ObjectRepository_Utility.PlaceOrderPage;

public class MonitorModule extends BaseClass {

	@Test
	    public void monitorModule() throws Throwable {
		//Create Object of Excelutility
		ExcelUtility elib = new ExcelUtility();
		

		String monitor = elib.getDataFromExcel("monitor", 1, 2).toString();
		System.out.println(monitor);
		String name = elib.getDataFromExcel("monitor", 1, 3).toString();
		String country = elib.getDataFromExcel("monitor", 1, 4).toString();
		String city = elib.getDataFromExcel("monitor", 1, 5).toString();
		String creditcard = elib.getDataFromExcel("monitor", 1, 6).toString();
		String month = elib.getDataFromExcel("monitor", 1, 7).toString();
		String year = elib.getDataFromExcel("monitor", 1, 8).toString();

		/*
		 * FileInputStream fis = new FileInputStream(
		 * "C:\\Users\\Win10\\eclipse-workspace\\DemoBlaze\\BlazeCommonData\\CommonData.properties"
		 * ); Properties pobj = new Properties(); pobj.load(fis); String BROWSER =
		 * pobj.getProperty("browser"); String URL = pobj.getProperty("url"); String
		 * USERNAME = pobj.getProperty("username"); String PASSWORD =
		 * pobj.getProperty("password");
		 */
		//WebDriver driver = null;
		//if (BROWSER.equals("chrome")) {
			//driver = new ChromeDriver();
		//} else if (BROWSER.equals("firefox")) {
			//driver = new FirefoxDriver();
		//} else {
			//driver = new ChromeDriver();
		//}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//driver.get(URL);
		
		//Navigate to homepage
		HomePage hp = new HomePage(driver);
		Thread.sleep(3000);
		hp.getMonitorLink().click();

		/*
		 * LoginPage lp = new LoginPage(driver); lp.getLoginLink().click();
		 * lp.getUserEdt().sendKeys(USERNAME); lp.getPasswordEdt().sendKeys(PASSWORD);
		 * lp.getLoginBtn().click();
		 */

		/*
		 * HomePage hps = new HomePage(driver); Thread.sleep(3000);
		 * hps.getMonitorLink().click();
		 */

		//Navigate to Monitor Module
		MonitorPage mp = new MonitorPage(driver);
		//Actions action = new Actions(driver);
		//action.scrollByAmount(0, 1000).perform();
		//Thread.sleep(3000);
		mp.getMonitor1().click();

		//Click on CartButton
		CartPage cp = new CartPage(driver);
		cp.getCartLink().click();
		cp.getPlaceorderBtn().click();

		//Enter All Detailes in Placeorderpage
		PlaceOrderPage pop = new PlaceOrderPage(driver);
		pop.getNameTxtField().sendKeys(name);
		pop.getCountrTxtField().sendKeys(country);
		pop.getCityTextField().sendKeys(city);
		pop.getCartTextField().sendKeys(creditcard);
		pop.getMonthTextField().sendKeys(month);
		pop.getYearTextField().sendKeys(year);

		pop.getPurchaseBtn().click();
		//pop.getCloseBtn().click();
		
		//Validation 
		MessagePage mps =new MessagePage(driver);
		Assert.assertEquals("Thank you for your purchase!",mps.getMessageValidate().getText());

		//driver.findElement(By.xpath("//button[text()='OK']")).click();
	//	String msg = driver.findElement(By.xpath("//h2[text()='Thank you for your purchase!']")).getText();
		//System.out.println(msg);
		
		//driver.quit();

	}

}
