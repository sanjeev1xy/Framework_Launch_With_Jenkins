package org.Testing.Pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Gender
{
    WebDriver driver;
    Properties pr;

    public Gender(WebDriver driver, Properties pr)
    {
        this.driver = driver;
        this.pr = pr;
    }

    public void Gender_fb() throws InterruptedException
    {
    	Thread.sleep(5000);
        // Gender
        WebElement Gender = driver.findElement(By.xpath(pr.getProperty("gender")));
        Gender.click();

        WebElement Gender1 = driver.findElement(By.xpath(pr.getProperty("gender1")));
        Gender1.click();
    }
}