package Generic_BaseUtility;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import GenericFileutility.ExcelUtility;
import GenericWebdriverutility.UtilityClassObject;
import Generic_DatabaseUtility.DataBaseUtility;
import Generic_FileUtility.FileUtility;
import Generic_WebDriverUtility.JavaUtility;
import ObjectRepository_Utility.HomePage;
import ObjectRepository_Utility.LoginPage;

@Listeners(Listner_Utility.ListenerImpClass.class)
public class BaseClass {
	// Create object
	public DataBaseUtility dLib = new DataBaseUtility();
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	
	
	public WebDriver driver = null;
	public static WebDriver sdriver =null;
	public ExtentSparkReporter spark;
	//public static ExtentReports report;

	@BeforeSuite(groups = {"smokeTest","regressionTest"})
	public void configBS() throws Throwable {
		System.out.println("==connect to DB,Report config===");
		dLib.getDbconnection();
	}
     // @Parameters("browser")
	@BeforeClass(groups = {"smokeTest","regressionTest"})
	public void configBC(/*String browser*/) throws Throwable {
		System.out.println("==Launch the Browser==");
		String BROWSER =  fLib.getDataFromPropertiesFile("browser");
      
 
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		sdriver=driver;
		UtilityClassObject.setDriver(driver);
	}

	@BeforeMethod(alwaysRun = true)
	public void configBM() throws Throwable {
		System.out.println("==Login==");
		String URL = fLib.getDataFromPropertiesFile("url");
		driver.get(URL);
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		
		LoginPage lp = new LoginPage(driver);
	
		lp.logintoApplication(USERNAME, PASSWORD);

	}

	@AfterMethod(groups = {"smokeTest","regressionTest"})
	public void configAM() throws Throwable {
		System.out.println("==Logout==");
		HomePage hp = new HomePage(driver);
		
	
	}

	@AfterClass(groups = {"smokeTest","regressionTest"})
	public void configAC() {
		driver.quit();
		System.out.println("==Close the Browser===");
	}

	@AfterSuite(groups = {"smokeTest","regressionTest"})
	public void configAs() {
		System.out.println("==close DB,Report Backup==");
	}

}
