package org.Testing.Utilities;

import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

public class LogsCapture
{
    public static void takeLog(String className, String msg)
    {
    	//DOMConfigurator.configure("../Automation_Jenkins/layout.xml");
    	DOMConfigurator.configure(System.getProperty("user.dir")+ "/layout.xml");
        Logger log = Logger.getLogger(className);
        log.info(msg);
    }
}


