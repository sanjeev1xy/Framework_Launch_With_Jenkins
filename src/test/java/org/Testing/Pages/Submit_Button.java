package org.Testing.Pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Submit_Button
{
    WebDriver driver;
    Properties pr;

    public Submit_Button(WebDriver driver, Properties pr)
    {
        this.driver = driver;
        this.pr = pr;
    }

    public void Submit_Button1() throws InterruptedException
    {
    	Thread.sleep(5000);
        // Submit Button
        WebElement Submit = driver.findElement(By.xpath(pr.getProperty("submit")));
        Submit.click();

        System.out.println("Successful");
    }
}