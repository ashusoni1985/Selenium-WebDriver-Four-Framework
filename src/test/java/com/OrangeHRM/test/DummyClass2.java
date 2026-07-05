package com.OrangeHRM.test;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyClass2 extends BaseClass {
	
	@Test
	public void dummyTest2() {
		
		SoftAssert softAssert = getSoftAssert();
		String title = getDriver().getTitle();
		ExtentManager.logStep("Verifying the application title");
		assert title.equals("OrangeHRM"): "Test Failed -- Title doesn't match";
		//assert.assertEquals(driver.getTitle(), "OrangeHRM1");
		assert title.equals("OrangeHRM"): "Test Failed -- Title doesn't match";
		logger.info("Title matched:");
		ExtentManager.logStep("Validation passed successfully");
		//softAssert.assertTrue(title.equals("OrangeHRM123"));
		//softAssert.assertTrue(title.equals("OrangeHRM"));
		//softAssert.assertAll();
		

}
}