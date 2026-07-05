package com.OrangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ExtentManager;

public class HomePageTest extends BaseClass{
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test
	public void verifyOrangeHRMLogo() {
		//ExtentManager.startTest("Verify application logo after login ");
		ExtentManager.logStep("Navigating to login page entering username and password");
		loginPage.login("admin","admin123");
		ExtentManager.logStep("Verifying the application logo is visible after successful login");
		Assert.assertTrue(homePage.verifyOrangeHRMLogo(),"Logo is not visible");
		ExtentManager.logStep("Validation passed successfully");
	}

}
