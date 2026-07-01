package org.Testing.TestScripts;

import org.Testing.Assertions.Assertions;
import org.Testing.Base.Base;
import org.Testing.Pages.Create_New_Account;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC1 extends Base
{
	@Test
	public void Test_Case_1() throws Exception
	{
		Thread.sleep(5000);
    
		test = extent.createTest("TC1 - Create Account");
		
	    Create_New_Account page =new Create_New_Account(driver, pr);
	    page.First_Sure_Name("STHUB","Testers");
	    WebElement firstName =driver.findElement(By.xpath(pr.getProperty("Name_First")));
	    String expectedResult =firstName.getAttribute("value");

	    Assert.assertEquals(expectedResult,"STHUB");
	    String[] msg=
	    {
	        "Assertion Passed",
	        "Assertion Failed"
	    };
	    Assertions.assert1("STHUB",expectedResult,msg);
	    System.out.println(driver.getCurrentUrl());
	    
	    test.info("TC1 executed");
	    
	    Thread.sleep(5000);
	}

}
