package org.Testing.Base;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.util.logging.Level;
import java.util.logging.Logger;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base 
{
	//public WebDriver driver;
	public ChromeDriver driver;
	public Properties pr;
	
@BeforeMethod
public void browserinvoke() throws IOException 
{

	Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE); // This may reduce some Selenium log output

	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();

    driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();

	//File f = new File("../Automation_Jenkins/ObjectRepo.properties");
	File f = new File(System.getProperty("user.dir")+ "/ObjectRepo.properties");
	FileReader fr = new FileReader(f);
	pr = new Properties();
	pr.load(fr);
}

@AfterMethod
public void close()
{
	if(driver!=null)
	{
	    driver.quit();
	}
}
}
