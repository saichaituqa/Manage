package com.hrm.utils;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import com.hrm.pages.Admin.AdminLoginPage;

public class BaseClass {
	
	public WebDriver driver;
	
	public fileUtility fu=new fileUtility();
	public WebdriverUtility wb=new WebdriverUtility();

	@BeforeSuite
	public void ConnectToDB() {
		
		System.out.println("Connected with database");
	}
	
	@BeforeClass
	public void openBrowser() throws IOException//(XmlSuite test)
	{
		
		System.out.println("Opening browser");
		
		String Browser=fu.readingPropertyData("browser");
		
//		String bro = test.getParameter("browser");
//		String un = test.getParameter("userName");
//		String pass = test.getParameter("password");
		
//		System.out.println(bro);
//		System.out.println(un);
//		System.out.println(pass);
		
		
		if(Browser.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(Browser.equalsIgnoreCase("Firefox")){
			
			driver=new FirefoxDriver();
		}
		else
		{
			driver=new EdgeDriver();
		}
	}
	
	@BeforeMethod
	public void LoginData() throws IOException {
		
		String url = fu.readingPropertyData("qa_url");
		System.out.println(url);
		String userName=fu.readingPropertyData("userName");
		System.out.println(userName);
		String password=fu.readingPropertyData("password");
		System.out.println(password);
		
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		AdminLoginPage adp=new AdminLoginPage(driver);
		adp.login(userName, password);
	
		System.out.println("Login with valid data");
	}
	
	@AfterMethod
	public void Logout() {
		System.out.println("Logout from the application");
	}
	
	@AfterClass
	public void closeBrowser(){
		
		System.out.println("Close the browser");
	}
	
	@AfterSuite
	public void CloseDB() {
		
		System.out.println("Close the database connection");
	}
}
