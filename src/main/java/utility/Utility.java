package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Utility 
{

	public WebDriver driver;
	
	public void screenshot(String name) throws IOException
	{ 	Date d= new Date();
		TakesScreenshot tsobj =(TakesScreenshot)driver;
		File SrcFile= tsobj.getScreenshotAs(OutputType.FILE);
		File DestFile=new File("./screenshot/failedTestCases/"+name+d+".png");
		FileHandler.copy(SrcFile, DestFile);}
	
	public String getPropFileData(String value) throws IOException
	{
		FileInputStream ip = new FileInputStream("./TestData\\config.properties");
		Properties prop = new Properties();
		prop.load(ip);
		String name=  prop.getProperty(value);
		return name;
	}
}
