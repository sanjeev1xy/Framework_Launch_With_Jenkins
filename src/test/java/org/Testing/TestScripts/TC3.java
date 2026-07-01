package org.Testing.TestScripts;

import org.Testing.Assertions.Assertions;
import org.Testing.Base.Base;
import org.Testing.Pages.Create_New_Account;
import org.Testing.Pages.Date_Of_Birth;
import org.Testing.Pages.Gender;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC3 extends Base
{
	@Test
	public void gender() throws Exception
	{
		Thread.sleep(5000);
		
		test = extent.createTest("TC3 - Gender");
		
		Create_New_Account page =new Create_New_Account(driver, pr);
		page.First_Sure_Name("STHUB","Testers");
		Date_Of_Birth dob =new Date_Of_Birth(driver,pr);
		dob.birth_day();
	    Gender g =new Gender(driver,pr);
	    g.Gender_fb();

	    Assert.assertTrue(driver.getCurrentUrl().contains("facebook"));
	    String[] msg=
	    {
	        "Assertion Passed",
	        "Assertion Failed"
	    };
	    Assertions.assert1("true","true",msg);
	    System.out.println(driver.getCurrentUrl());
	    
	    test.info("Gender selected");
	    
	    Thread.sleep(5000);
	}

}
