package com.OrangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test(dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
	public void verifyValidLoginTest(String userName,  String password) {
		//ExtentManager.startTest("Valid Login Test");
		ExtentManager.logStep("Navigating to login page entering username and password");
		loginPage.login(userName, password);
		ExtentManager.logStep("Verifying the Admin tab is visible after successful login");
		Assert.assertTrue(homePage.isAdminTabVisible(), "Admin tab should be visible after successful login");
		ExtentManager.logStep("Validation passed successfully");
		homePage.logout();
		ExtentManager.logStep("Logged out successfully!");
		staticWait(5);
	}
	
	@Test(dataProvider = "inValidLoginData", dataProviderClass = DataProviders.class)
	public void invalidLoginTest(String userName, String password) {
		//ExtentManager.startTest("In-valid Login Test");
		ExtentManager.logStep("Navigating to login page entering username and password");
		loginPage.login(userName, password);
		String expectedMessage ="Invalid credentials11";
		Assert.assertTrue(loginPage.verifyErrorMessage(expectedMessage), "Test Failed: Invalid Error Message");
		ExtentManager.logStep("Validation passed successfully");
		ExtentManager.logStep("Logged out successfully!");
	}
}