package org.Testing.Trigger;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class Runner_Listener
{
	//@Test
	//public void Trigger_Runner() throws BiffException, IOException
    public static void main(String[] args) throws BiffException, IOException
    {
        XmlSuite xS = new XmlSuite(); // Suite object
        xS.setName("Suite1"); // Suite name

        // ADD THESE 3 LINES — enables parallel + registers listener
        xS.setParallel(XmlSuite.ParallelMode.CLASSES);
        xS.setThreadCount(5);
        xS.addListener("org.Testing.Listener.ListenerClass");

        XmlTest xT = new XmlTest(xS); // Test object

        //File f = new File("../Automation_Jenkins/KeyDriven_Framework_FB_Create_Account.xls"); // Excel file
        File f = new File(System.getProperty("user.dir")+ "/KeyDriven_Framework_FB_Create_Account.xls");

        Workbook wk = Workbook.getWorkbook(f);
        Sheet s = wk.getSheet(0);

        int rows = s.getRows();

        ArrayList<XmlClass> al = new ArrayList<XmlClass>();

        for (int i = 1; i < rows; i++)
        {
            Cell c = s.getCell(4, i);

            if (c.getContents().equals("Y"))
            {
                Cell pkg = s.getCell(2, i);
                Cell class_name = s.getCell(3, i);

                String v = pkg.getContents() + "." + class_name.getContents();

                XmlClass c1 = new XmlClass(v); // XmlClass object
                al.add(c1);
            }
        }

        System.out.println(al.size());

        xT.setClasses(al);

        ArrayList<XmlTest> al2 = new ArrayList<XmlTest>();
        al2.add(xT);

        xS.setTests(al2);

        ArrayList<XmlSuite> al3 = new ArrayList<XmlSuite>();
        al3.add(xS);

        TestNG t = new TestNG();
        t.setXmlSuites(al3);
        t.run();
    }
}