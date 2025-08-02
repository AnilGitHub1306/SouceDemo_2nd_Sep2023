package com.SouceDemo.pomClass.Package;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.Utility;

public class logInclass 
{
	private WebDriver driver;
	
	public logInclass(WebDriver driver)
	{	this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='user-name']") private WebElement userName;
	@FindBy(xpath="//input[@id='password']") private WebElement password;
	@FindBy(xpath="//input[@id='login-button']") private WebElement logInButton;
	@FindBy(xpath="//img[@class='bot_column']") private WebElement logo;
	
	public void sendUserName1() throws IOException
	{	userName.clear();
		userName.sendKeys("standard_user");}
	
	public void sendUserName2() throws InterruptedException //throws IOException
	{	userName.clear();
		userName.sendKeys("locked_out_user");}
	
	public void sendUserName3() throws IOException
	{	userName.clear();
		userName.sendKeys("problem_user");}
	
	public void sendUserName4() throws IOException
	{	userName.clear();
		userName.sendKeys("performance_glitch_user");}
	
	public void sendPassword()
	{	password.clear();
		password.sendKeys("secret_sauce");}
	
	
	public void ClickLogInButton()
	{logInButton.click();}
	
	
	public String logInPageTitle()
	{	String Title = driver.getTitle();
		return Title;}
	
	public boolean logoIsDisplay()
	{
		boolean logispresent = logo.isDisplayed();
		return logispresent;
	}
	
	
}
