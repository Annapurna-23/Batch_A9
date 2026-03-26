package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Dashboardpage {
      
	  private By dashboard=By.xpath("//h6[.='Dashboard']");
	  private By profileOption=By.xpath("//span[@class='oxd-userdropdown-tab']");
	  private By logout=By.xpath("//a[.='logout']");
	  private By pim=By.xpath("//span[.='PIM']");
	  private WebDriver driver;
	  
	  public  Dashboardpage(WebDriver driver) {
		  this.driver=driver;	  
	  }
	  public WebElement getdashboard() {
		  WebElement dashboardelement = driver.findElement(dashboard);
		  return dashboardelement;
	  }
	  public void clickOption() {
	  driver.findElement(profileOption).click();
	  }
	  public void clickLogout() {
		  driver.findElement(logout).click();
	  }
	  public void clickPim() {
		  driver.findElement(pim).click();
		
		
	  }
}
