package com.hrm.pages.pim;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;

public class addEmployeePage {
	
	@FindBy(xpath="//span[text()='PIM']")
	private WebElement PIM;
	
	@FindBy(xpath="//a[text()='Add Employee']")
	private WebElement addEmployee;

	@FindBy(xpath="//input[@name='firstName']")
	private WebElement firstName;
	
	@FindBy(xpath="//input[@name='middleName']")
	private WebElement middleName;
	
	@FindBy(xpath="//input[@name='lastName']")
	private WebElement lastName;
	
	public WebDriver driver;
	
	public addEmployeePage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getPIM() {
		return PIM;
	}
	
	public WebElement getaddEmployee() {
		return addEmployee;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public void setFirstName(WebElement firstName) {
		this.firstName = firstName;
	}

	public WebElement getMiddleName() {
		return middleName;
	}

	public void setMiddleName(WebElement middleName) {
		this.middleName = middleName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public void setLastName(WebElement lastName) {
		this.lastName = lastName;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	
	
}
