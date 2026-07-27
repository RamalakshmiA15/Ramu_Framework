package com.omrbranch.testng;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.omrbranch.day5.utility.BaseClass;
import com.omrbranch.page.LoginPage;

public class LoginPageTestNG extends BaseClass{
	@BeforeClass
	public static void beforeClass() throws IOException {
		browserLaunch();
		enterApplicationUrl("https://www.omrbranch.com/");
		maximizeWindow();
		implicitWait();

	}
	
	@Test(priority = -5)
	private void verifyLogin() {
		
		LoginPage loginPage = new LoginPage();
		loginPage.login("lakshmiBHarathi15@gmail.com", "Ramu15@greens");
		
	}

	

}
