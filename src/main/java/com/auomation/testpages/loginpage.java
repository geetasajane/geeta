package com.auomation.testpages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.auomation.testbase.TestBase;

public class loginpage extends TestBase
{
	public loginpage()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@data-qa='login-email']")
    WebElement Userid;
    
    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passward;
    
    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement login;
    
    public void enterUsername(String Username )
    {
    	Userid.sendKeys(Username);
    }
    
    public void Passward(String Passward )
    {
    	passward.sendKeys(Passward);
    }
    
    public void clicklogin()
    {
    	login.click();
    }

	
    
}


