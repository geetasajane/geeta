package com.auomation.testcases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.auomation.testbase.TestBase;
import com.auomation.testpages.HomePage;

public class HomeTestCase extends TestBase 
{
	HomePage home;
	HomeTestCase()
	{
		super();
	}
	@BeforeMethod
	void init()
	{
		Inisialization();
		home=new HomePage();
	}
	@AfterMethod
	void teardown()
	{
		driver.quit();
	}
	@Test
	void verifyloadloginpage()
	{
		home.click();
		String actualurl = driver.getCurrentUrl();
		
		String expectedurl = "https://www.automationexercise.com/login";
		
		Assert.assertEquals(actualurl,expectedurl);
	}
	@Test
	void verifycategoryVisible()
	{
		Assert.assertEquals(true,home.categoryvisibility());	
	}
}
