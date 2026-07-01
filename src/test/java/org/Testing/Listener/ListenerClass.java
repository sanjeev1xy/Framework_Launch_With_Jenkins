package org.Testing.Listener;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.Testing.Base.Base;
import org.Testing.Utilities.ScreenShotCapture;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ITestListener
{

    @Override
    public void onTestStart(ITestResult result)
    {
        System.out.println("TEST STARTED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result)
    {
        System.out.println("TEST PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result)
    {
        System.out.println("TEST FAILED: " + result.getName());

        Base base = (Base) result.getInstance();

        WebDriver driver = base.driver;

        if(driver != null)
        {
            try
            {
                String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

                String screenshotDir = System.getProperty("user.dir") + "/Screenshots/";

                File dir = new File(screenshotDir);

                if(!dir.exists())
                {
                    dir.mkdirs();
                }

                String filePath = screenshotDir + result.getName() + "_" + timeStamp + ".png";

                ScreenShotCapture.takeScreenShot(driver, filePath);

                System.out.println("Screenshot saved at : " + filePath);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result)
    {
        System.out.println("TEST SKIPPED: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context)
    {
        System.out.println("===== TEST SUITE STARTED =====");
    }

    @Override
    public void onFinish(ITestContext context)
    {
        System.out.println("===== TEST SUITE FINISHED =====");
    }
}