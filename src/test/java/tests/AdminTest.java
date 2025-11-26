package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.AdminPage;
import pages.LoginPage;

public class AdminTest extends BaseClass {
	@Test
	public void admintest() {
		
		LoginPage login = new LoginPage(driver);
		login.enterusername("Admin");
		login.enterpassword("admin123");
		login.clicklogin(); 		
		
		AdminPage admin = new AdminPage(driver);
		admin.clickadmin();
		admin.clickadd();
	}
	

}
