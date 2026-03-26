package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
     private By usn=By.name("username");
     private By psw=By.name("password");
     private By loginbtn=By.xpath("//button[@type='submit']");
     private WebDriver driver;
     
     public Loginpage(WebDriver driver) {
    	 this.driver=driver;
     }
     public void enterUsername(String text)
     {
    	 driver.findElement(usn).sendKeys(text);
     }
     public void enterpassword(String text)
     {
    	 driver.findElement(psw).sendKeys(text);
     }
     public void clickLoginbtn()
     {
    	 driver.findElement(loginbtn).click();
     }
}
