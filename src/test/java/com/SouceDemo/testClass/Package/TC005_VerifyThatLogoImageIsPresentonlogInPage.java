package com.SouceDemo.testClass.Package;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.SouceDemo.pomClass.Package.logInclass;

public class TC005_VerifyThatLogoImageIsPresentonlogInPage extends BaseClass
{
	logInclass lc; 
	
	
	public void VerifyThatLogoImageIsPresentonlogInPage()
	{
		logInclass lc = new logInclass(driver);
		
		boolean actualLogoIsDisplyed = lc.logoIsDisplay();
		System.out.println("**********actual Logo Is Displyed ? = "+actualLogoIsDisplyed+"**********");
		Assert.assertTrue(actualLogoIsDisplyed);
		
	}

}
