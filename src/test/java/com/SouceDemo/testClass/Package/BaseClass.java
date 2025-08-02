package com.SouceDemo.testClass.Package;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import utility.Utility;

public class BaseClass 
{
	public WebDriver driver=null;
	public Utility util ;
	
	@BeforeTest
	public void setUp()
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		System.out.println("**********Chrome browser is opened**********");
		
		driver.manage().window().maximize();
		System.out.println("**********Browser is maximised**********");
		
		driver.manage().deleteAllCookies();
		System.out.println("**********all cookies are deleted**********");
		
	//	driver.manage().timeouts().pageLoadTimeout(10, TimeUnit.SECONDS);
		System.out.println("**********Page load time given**********");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		System.out.println("**********Implicitly wait is applied**********");
		
		driver.get("https://www.saucedemo.com/v1/");
		System.out.println("**********URL is opened**********");
	}
	
	@AfterTest
	public void tearDown(/*ITestResult result*/) throws IOException
	{
//		if(ITestResult.FAILURE==result.getStatus())
//		{	
//			util.screenshot(result.getName());
//			TakesScreenshot ts =(TakesScreenshot)driver;
//		 	File sourceFile = ts.getScreenshotAs(OutputType.FILE);
//		 	File destFile = new File("./screenshot/failedTestCases/"+result.getName()+".png");
//		 	FileHandler.copy(sourceFile, destFile);
	//	}
		
		driver.quit();
		System.out.println("****************************************Browser is closed****************************************");
	}
}
