package testExecution;

import org.testng.Assert;
import org.testng.annotations.Test;

import generic.BasePage;

   public class TestCase_01 extends BasePage  {
	   
	@Test
     public void verifyDashboard() {
     String Expected_Result = "Dashboard";
	   String Actual_Result = dp.getdashboard().getText();
	   Assert.assertEquals(Expected_Result, Actual_Result);
	   System.out.println("Dashboard Verified");
	   
	
	}
}
