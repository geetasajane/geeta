package com.auomation.testpages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.auomation.testbase.TestBase;
public class Dashboard extends TestBase
{
	public Dashboard()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//li[10]//a[1]")
    WebElement Username;
	
	public String logedinuser()
	{
		String Uname = Username.getText();
		return Uname;
	}
  
}
