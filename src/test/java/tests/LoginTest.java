package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {
	
	@Test
	public void verifyLogin() {
		LoginPage login = new LoginPage();
		
		login.login(ConfigReader.getUsername(), ConfigReader.getPassword());
	}

}
