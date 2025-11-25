package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class LoginTest extends BaseClass {
	@Test
	public void logintest() {
		LoginPage login = new LoginPage(driver);
		login.enterusername("Admin");
		login.enterpassword("admin123");
		login.clicklogin();
	}
	
	

}
