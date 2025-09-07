package com.auomation.testpages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.auomation.testbase.TestBase;

public class HomePage extends TestBase
{
	public HomePage()
	{
		super();
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[normalize-space()='Signup / Login']")
     WebElement login_link;
	
	@FindBy(xpath = "//h2[normalize-space()='Category']")
    WebElement Category;
	public void click()
	{
		login_link.click();
	}
	public boolean categoryvisibility()
	{
		boolean Status = Category.isDisplayed();
		return Status;
	}
}
