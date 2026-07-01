package org.Testing.TestScripts;

import org.Testing.Base.Base;
import org.Testing.Pages.Create_New_Account;
import org.Testing.Pages.Date_Of_Birth;
import org.Testing.Pages.Gender;
import org.Testing.Pages.Mobile_Number;
import org.Testing.Pages.New_Password;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC5 extends Base 
{
    @Test
    public void New1_Password() throws Exception 
    {
    	test = extent.createTest("TC5 - Password");
    	
        Create_New_Account page = new Create_New_Account(driver, pr);
        page.First_Sure_Name("STHUB", "Testers");

        Date_Of_Birth dob = new Date_Of_Birth(driver, pr);
        dob.birth_day();

        Gender g = new Gender(driver, pr);
        g.Gender_fb();

        Mobile_Number number = new Mobile_Number(driver, pr);
        number.Phone_Number();

        New_Password pass = new New_Password(driver, pr);
        pass.Password_New();

        WebElement password = driver.findElement(By.xpath(pr.getProperty("Password")));

        String actual = password.getAttribute("value");

        Assert.assertTrue(actual.contains("8699415693"));

        System.out.println("TC5 Passed");
        
        test.info("Password entered");
    }
}