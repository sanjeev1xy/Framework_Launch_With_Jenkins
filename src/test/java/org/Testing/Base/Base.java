package org.Testing.Base;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import org.Testing.Utilities.ExtentManager;


public class Base 
{
    public ChromeDriver driver;
    public Properties pr;

    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeMethod
    public void setup() throws Exception 
    {

        if (extent == null) 
        {
            extent = ExtentManager.getExtentReport();
        }

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        File f = new File(System.getProperty("user.dir") + "/ObjectRepo.properties");
        FileReader fr = new FileReader(f);
        pr = new Properties();
        pr.load(fr);
    }

    @AfterMethod
    public void tearDown(ITestResult result) 
    {

        if (result.getStatus() == ITestResult.SUCCESS) 
        {
            test.log(Status.PASS, "Test Passed");
        } 
        else if (result.getStatus() == ITestResult.FAILURE) 
        {
            test.log(Status.FAIL, result.getThrowable());
        }

        driver.quit();

        extent.flush();
    }
}

/*
 //For Cross Browser Testing Base Class
 
package org.Testing.Base;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;

import org.Testing.Utilities.ExtentManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base
{
    public WebDriver driver;
    public Properties pr;

    public static ExtentReports extent;
    public static ExtentTest test;

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) throws Exception
    {
        if(extent == null)
        {
            extent = ExtentManager.getExtentReport();
        }

        if(browser.equalsIgnoreCase("chrome"))
        {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        else if(browser.equalsIgnoreCase("firefox"))
        {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }
        else if(browser.equalsIgnoreCase("edge"))
        {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
        else
        {
            throw new Exception("Invalid Browser : " + browser);
        }

        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        File f = new File(System.getProperty("user.dir") + "/ObjectRepo.properties");
        FileReader fr = new FileReader(f);

        pr = new Properties();
        pr.load(fr);
    }

    @AfterMethod
    public void tearDown(ITestResult result)
    {
        if(result.getStatus() == ITestResult.SUCCESS)
        {
            test.log(Status.PASS, "Test Passed");
        }
        else if(result.getStatus() == ITestResult.FAILURE)
        {
            test.log(Status.FAIL, result.getThrowable());
        }

        if(driver != null)
        {
            driver.quit();
        }

        extent.flush();
    }
}*/