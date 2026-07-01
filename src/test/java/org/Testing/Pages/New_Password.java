package org.Testing.Pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class New_Password
{
    WebDriver driver;
    Properties pr;

    public New_Password(WebDriver driver, Properties pr)
    {
        this.driver = driver;
        this.pr = pr;
    }

    public void Password_New() throws InterruptedException
    {
    	Thread.sleep(5000);
        // New Password
        WebElement New_Password = driver.findElement(By.xpath(pr.getProperty("Password")));
        New_Password.sendKeys("8699415693");
    }
}