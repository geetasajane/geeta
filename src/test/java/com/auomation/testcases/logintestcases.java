package com.auomation.testcases;
import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.auomation.testbase.TestBase;
import com.auomation.testpages.Dashboard;
import com.auomation.testpages.HomePage;
import com.auomation.testpages.loginpage;

public class logintestcases extends TestBase 
{
	HomePage home;
	loginpage login;
	Dashboard dash;
	logintestcases()
	{
		super();
	}
	@BeforeMethod
	void init()
	{
		Inisialization();
		home=new HomePage();
		login=new loginpage();
		dash = new Dashboard();
	}
	@AfterMethod
	void teardown()
	{
		driver.quit();
	}
	@Test
	
	void verify_validlogin()
	{
		home.click();
		login.enterUsername("geetasajane@gmail.com");
		login.Passward("12345");
		login.clicklogin();
		
		String ExpectedUser= dash.logedinuser();
		assertEquals(ExpectedUser,"Logged in as geetanjali");
	
	}
}
