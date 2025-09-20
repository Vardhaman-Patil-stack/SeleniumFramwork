package com.qa.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.qa.opencart.exception.BrowserException;

public class DriverFactory {
	OptionManager optionmanager;
	Properties prop;
WebDriver driver;

public WebDriver intiDriver(Properties prop) {
	String browserName= prop.getProperty("browser");
	System.out.println("Browser Name is:"+browserName);
	
	optionmanager = new OptionManager(prop);
	
	switch (browserName.trim().toLowerCase()) {
	case "chrome":
		driver=new ChromeDriver(optionmanager.getChromeOptions());
		break;
	case "firefox":
		driver=new FirefoxDriver(optionmanager.getFirefoxOptions());
		break;
    case "edge":
		driver=new EdgeDriver(optionmanager.getEdgeOptions());
		break;


	default:
		System.out.println("Plese pass the right browser:"+browserName);
		throw new BrowserException("Browser not found");
	}
	
	
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get(prop.getProperty("url"));
	return driver;
	
}

public Properties initProp() {
	prop=new Properties();
	try {
		FileInputStream ip = new FileInputStream("./src/test/resourcess/confirgure/confirgure.properties");
		prop.load(ip);
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return prop;
	
}
}
