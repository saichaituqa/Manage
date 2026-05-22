package com.hrm.pages.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminLoginPage {

	@FindBy(xpath="//input[@name='username']")
	private WebElement Username;
	
	
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement Password;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement LoginButton;

	public WebDriver driver;
	
	public AdminLoginPage(WebDriver driver) {
		
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	
	public WebElement getUsername() {
		return Username;
	}
	

	
	public WebElement getPassword() {
		return Password;
	}
	
	public void setUsername(WebElement username) {
		this.Username = username;
	}
	
	public void setPassword(WebElement password) {
		this.Password = password;
	}
	
	public void login(String userName,String password) {
		Username.sendKeys(userName);
		Password.sendKeys(password);
		LoginButton.click();
	}
	
}
