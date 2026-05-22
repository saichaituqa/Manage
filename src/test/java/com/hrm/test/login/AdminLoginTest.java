package com.hrm.test.login;

import java.io.IOException;
import java.time.Duration;
import org.testng.annotations.Test;

import com.hrm.pages.Admin.AdminLoginPage;
import com.hrm.utils.BaseClass;
import com.hrm.utils.fileUtility;

public class AdminLoginTest extends BaseClass{
	
	@Test
	public void loginWithValidCredentials() throws IOException {
		
		System.out.println("Got Executed");
	}
}
