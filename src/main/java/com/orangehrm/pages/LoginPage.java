package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {

	private ActionDriver actionDriver;
	
	//Define user name locator using By class
	private By userNameField = By.name("username");
	//Define password locator using By class
	private By passwordField = By.name("password");
	//Define login button locator using By class
	private By btnLogin = By.xpath("//button[@type='submit']");
	//Define error message locator using By class
	private By errorMessage = By.xpath("//p[text()='Invalid credentials']");
	
	public LoginPage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
		
	}
	
	//Method to login
	public void login(String username, String password) {
		actionDriver.enterText(userNameField, username);
		actionDriver.enterText(passwordField, password);
		actionDriver.click(btnLogin);
		
	}
	
	//Method to check if error message is displayed for invalid credential
	public boolean isErrorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}
	
	//Method to get error message text 
	public String getErrorMessageText() {
		return actionDriver.getText(errorMessage);
	}
	
	//verify the error message is correct or not 
	public boolean verifyErrorMessage(String expectedError) {
		return actionDriver.compareText(errorMessage, expectedError);
	}
}
