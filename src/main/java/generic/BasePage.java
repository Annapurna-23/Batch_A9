package generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pageLayers.Dashboardpage;
import pageLayers.Loginpage;

public class BasePage {
	
	public WebDriver driver;
	public Dashboardpage dp;
	public Loginpage lp;
	public AddEmployeePage aep;
	
	
	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		lp =new Loginpage(driver);
		dp =new Dashboardpage(driver);
		aep=new AddEmployeePage(driver);
		lp.enterUsername("Admin");
		lp.enterpassword("admin123");
		lp.clickLoginbtn();
	}
	@AfterMethod
	public void tearDown()
	{
		dp.clickOption();
		dp.clickLogout();
		driver.quit();
	}

}
