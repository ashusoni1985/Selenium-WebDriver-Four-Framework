package com.OrangeHRM.test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyClass extends BaseClass {
	
	@Test
	public void dummyTest() {
		//ExtentManager.startTest("This is the dummy test to match application title from dummy class 1 ");
		String title = getDriver().getTitle();
		ExtentManager.logStep("Verifying the application title");
		assert title.equals("OrangeHRM"): "Test Failed -- Title doesn't match";
		//assert.assertEquals(driver.getTitle(), "OrangeHRM1");
		ExtentManager.logSkip("This case is skipped");
		throw new SkipException("Skipping the test as part of testing");
}
}