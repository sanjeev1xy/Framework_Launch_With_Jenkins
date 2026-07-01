package org.Testing.TestScripts;

import org.Testing.Base.Base;
import org.Testing.Pages.Create_New_Account;
import org.Testing.Pages.Date_Of_Birth;
import org.Testing.Pages.Gender;
import org.Testing.Pages.Mobile_Number;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC4 extends Base 
{
    @Test
    public void Number_Phone() throws Exception 
    {
    	test = extent.createTest("TC4 - Mobile");
    	
        Create_New_Account page = new Create_New_Account(driver, pr);
        page.First_Sure_Name("STHUB", "Testers");

        Date_Of_Birth dob = new Date_Of_Birth(driver, pr);
        dob.birth_day();

        Gender g = new Gender(driver, pr);
        g.Gender_fb();

        Mobile_Number number = new Mobile_Number(driver, pr);
        number.Phone_Number();

        WebElement phone = driver.findElement(By.xpath(pr.getProperty("Contact_Number")));

        String actual = phone.getAttribute("value");

        Assert.assertTrue(actual.contains("8969204470"));

        System.out.println("TC4 Passed");
        
        test.info("Mobile entered");
    }
}