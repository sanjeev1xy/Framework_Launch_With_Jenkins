package org.Testing.Pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Date_Of_Birth
{
    WebDriver driver;
    Properties pr;

    public Date_Of_Birth(WebDriver driver, Properties pr)
    {
        this.driver = driver;
        this.pr = pr;
    }

    public void birth_day()
    {
        // Select Day
        WebElement day = driver.findElement(By.xpath(pr.getProperty("Day")));
        day.click();

        WebElement day1 = driver.findElement(By.xpath(pr.getProperty("Day1")));
        day1.click();

        // Select Month
        WebElement month = driver.findElement(By.xpath(pr.getProperty("Month1")));
        month.click();

        WebElement month1 = driver.findElement(By.xpath(pr.getProperty("Month2")));
        month1.click();

        // Select Year
        WebElement year = driver.findElement(By.xpath(pr.getProperty("Year1")));
        year.click();

        WebElement year1 = driver.findElement(By.xpath(pr.getProperty("Year2")));
        year1.click();
    }
}