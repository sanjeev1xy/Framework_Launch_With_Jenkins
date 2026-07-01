package org.Testing.TestScripts;

import org.Testing.Base.Base;
import org.Testing.Pages.Create_New_Account;
import org.Testing.Pages.Date_Of_Birth;
import org.Testing.Pages.Gender;
import org.Testing.Pages.Mobile_Number;
import org.Testing.Pages.New_Password;
import org.Testing.Pages.Submit_Button;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC6 extends Base 
{
    @Test
    public void Button_Submit() throws Exception 
    {

        test = extent.createTest("TC6 - Submit");
    	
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

        Submit_Button submit = new Submit_Button(driver, pr);
        submit.Submit_Button1();

        Assert.assertTrue(driver.getCurrentUrl().contains("facebook"));

        System.out.println("TC6 Passed");
        
        test.info("Form submitted");
    }
}