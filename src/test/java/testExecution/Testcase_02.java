package testExecution;

import org.testng.annotations.Test;

import generic.BasePage;

public class Testcase_02 extends BasePage {
	
	@Test
      public void addEmployee()
      {
    	  dp.clickPim();
    	  aep.ClickAddEmp();
    	  aep.enterFirstName("aiden");
    	  aep.clicksave();
      }
}
