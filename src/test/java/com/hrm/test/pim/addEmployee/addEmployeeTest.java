package com.hrm.test.pim.addEmployee;

import org.testng.annotations.Test;

import com.hrm.pages.pim.addEmployeePage;
import com.hrm.utils.BaseClass;
import com.hrm.utils.WebdriverUtility;

public class addEmployeeTest extends BaseClass {

	@Test
	public void addEmployee() {
		
		WebdriverUtility wb=new WebdriverUtility();
		wb.maximizewindow(driver);
		wb.implicitWait(driver, 10);
		addEmployeePage ad=new addEmployeePage(driver);
		ad.getPIM().click();
		ad.getaddEmployee().click();
		ad.getFirstName().sendKeys("ravi");
		ad.getMiddleName().sendKeys("raja");
		ad.getLastName().sendKeys("varma");
		System.out.println("Employee Added");
	}
	
}
