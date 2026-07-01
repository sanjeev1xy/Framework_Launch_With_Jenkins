package org.Testing.Pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Mobile_Number
{
    WebDriver driver;
    Properties pr;

    public Mobile_Number(WebDriver driver, Properties pr)
    {
        this.driver = driver;
        this.pr = pr;
    }

    public void Phone_Number() throws InterruptedException
    {
    	Thread.sleep(5000);
        // Mobile Number
        WebElement Mobile_Number = driver.findElement(By.xpath(pr.getProperty("Contact_Number")));
        Mobile_Number.sendKeys("8969204470");
    }
}