/*
public class ScreenShotCapture
{
    public static void takeScreenShot(ChromeDriver driver, String filePath) throws IOException
    {
        File f = driver.getScreenshotAs(OutputType.FILE);
        //FileUtils.copyFile(f, new File("E:\\Study\\Interview Preparation\\Screenshot\\screen.png"));
        FileUtils.copyFile(f,new File(filePath));
    }
}
*/
package org.Testing.Utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShotCapture
{
    public static void takeScreenShot(WebDriver driver, String filePath) throws IOException
    {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File dest = new File(filePath);

        FileUtils.copyFile(src, dest);
    }
}