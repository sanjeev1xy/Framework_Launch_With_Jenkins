package org.Testing.TestScripts;

import org.Testing.Assertions.Assertions;
import org.Testing.Base.Base;
import org.Testing.Pages.Create_New_Account;
import org.Testing.Pages.Date_Of_Birth;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC2 extends Base
{
	@Test
	public void Test_Case_2() throws Exception
	{
		Thread.sleep(5000);
		
		test = extent.createTest("TC2 - DOB");
	
	    Create_New_Account page =new Create_New_Account(driver, pr);
	    page.First_Sure_Name("STHUB","Testers");
	    Date_Of_Birth dob =new Date_Of_Birth(driver,pr);
	    dob.birth_day();

	    Assert.assertTrue(driver.getCurrentUrl().contains("facebook"));
	    String[] msg=
	    {
	        "Assertion Passed",
	        "Assertion Failed"
	    };
	    Assertions.assert1("true","true",msg);
	    System.out.println(driver.getTitle());
	    
	    test.info("DOB selected");
	    
	    Thread.sleep(5000);
	}

}
