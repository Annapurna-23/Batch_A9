package generic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage {
	private By addemp=By.xpath("//a[.='Add Employee']");
	private By firstname=By.name("firstName");
	private By lastname=By.name("lastName");
	private By save=By.xpath("//button[@type='submit']");
	private WebDriver driver;
	
	public AddEmployeePage(WebDriver driver) {
		this.driver=driver;
	}
    public void ClickAddEmp() {
    	driver.findElement(addemp).click();
    }
    public void enterFirstName(String text) {
    	driver.findElement(firstname).sendKeys(text);
    }
    public void EnterLastName(String text) {
    	driver.findElement(lastname).sendKeys(text);
    } 
    public void clicksave() {
    	driver.findElement(save).click();
    }
}
