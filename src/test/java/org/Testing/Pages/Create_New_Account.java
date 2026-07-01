package org.Testing.Pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Create_New_Account
{
    WebDriver driver;
    Properties pr;

    public Create_New_Account(WebDriver driver, Properties pr)
    {
        this.driver = driver;
        this.pr = pr;
    }

    public void First_Sure_Name(String First_Name, String Sur_Name) throws InterruptedException
    {
        Thread.sleep(4000);
    	//WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
    	
        // Click Create New Account
        WebElement Creat_Account = driver.findElement(By.xpath(pr.getProperty("New_Account_Create")));
        Creat_Account.click();

        Thread.sleep(4000);

        // First Name
        WebElement First_Name1 = driver.findElement(By.xpath(pr.getProperty("Name_First")));
        First_Name1.sendKeys(First_Name);

        Thread.sleep(2000);

        // Surname
        WebElement Sur_Name1 = driver.findElement(By.xpath(pr.getProperty("Last_Name")));
        Sur_Name1.sendKeys(Sur_Name);
    }
}