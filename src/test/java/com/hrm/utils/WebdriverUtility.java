package com.hrm.utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class WebdriverUtility {

	public void maximizewindow(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	public void implicitWait(WebDriver driver,int time)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}
}
