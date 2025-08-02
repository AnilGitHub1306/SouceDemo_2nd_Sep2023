package com.SouceDemo.testClass.Package;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.SouceDemo.pomClass.Package.logInclass;

public class TC002_VerifyLogInFunctionalityByValidCredential extends BaseClass
{
	
	public void VerifyLogInFunctionalityByValidCredential() throws IOException, InterruptedException
	{
		logInclass lc = new logInclass(driver);
		lc.sendUserName2();
		System.out.println("**********UserName is entered**********");
		
		lc.sendPassword();
		System.out.println("**********Password is entered**********");
		
		lc.ClickLogInButton();
		System.out.println("**********LogIn Button clicked**********");
		
		String actualTitle= lc.logInPageTitle();
		System.out.println("**********Actual logIn Page Title is  - "+actualTitle+"**********");
		
		String expectedTitle = "Swag Labs";
		System.out.println("**********Expected logIn Page Title is  - "+expectedTitle+"**********");
		
		Assert.assertEquals(actualTitle,expectedTitle);
	}
}
