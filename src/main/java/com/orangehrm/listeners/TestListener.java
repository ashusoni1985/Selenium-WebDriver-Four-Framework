package com.orangehrm.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

public class TestListener implements ITestListener, IAnnotationTransformer  {
	//Triggered when test start
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		//Start logging in extent report
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started: "+testName);
	}

	//Triggered when Test Success
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logStepWithScreenShot(BaseClass.getDriver(), "Test Passed Successfully!", "Test End: "+testName+ " - ✔ Test Passed");
		
	}

	//Triggered when Test Fail
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMessage = result.getThrowable().getMessage();
		ExtentManager.logStep(failureMessage);
		ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed!", "Test End: "+testName+ " - ❌ Test Failed");
	}

	//Triggered when Test skips
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logSkip("Test Skipped "+testName);
	}
	//Triggered when suite start
	@Override
	public void onStart(ITestContext context) {
		//Initialize the extent report
		ExtentManager.getReporter();
		
	}
	//Triggered when suite end
	@Override
	public void onFinish(ITestContext context) {
		//Flush the extent report
		ExtentManager.endTest();
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
		
		
	}



	
}
