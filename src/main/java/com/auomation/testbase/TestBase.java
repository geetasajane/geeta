package com.auomation.testbase;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
public class TestBase 
{
	public static Properties prop;
	public static WebDriver driver;
	public TestBase()
	{
		try
		{
			prop =new Properties();
			FileInputStream Fis = new FileInputStream ("C:\\Users\\Dell\\eclipse-workspace\\com.auomation\\src\\main\\java\\com\\auomationConfig\\Config.properties ");
			prop.load(Fis);
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}
public void Inisialization()
	{
	String Browsername = prop.getProperty("Browser");
	if(Browsername.equals("chrome"))
	{
		driver = new ChromeDriver();
	}
	else
	{
		driver = new FirefoxDriver();
	}
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10) );
	driver.get(prop.getProperty("url"));
	}
}
