package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {
		
		private ActionDriver actionDriver;
		
		private By adminTab = By.xpath("//span[text()='Admin']");
		
		private By userIDButton = By.className("oxd-userdropdown-name");
		
		private By logOutButton = By.xpath("//a[text()='Logout']");
		
		private By orangeHRMLogo = By.xpath("//div[@class='oxd-brand-banner']//img");
		
		//Initialize the Action driver object by passing web driver instance
		public HomePage(WebDriver driver) {
			this.actionDriver = BaseClass.getActionDriver();
			
		}
		
		//Method to verify the Admin tab is displayed
		public boolean isAdminTabVisible() {
			return actionDriver.isDisplayed(adminTab);
			
		}
		//Method to verify the orange hrm logo 
		public boolean verifyOrangeHRMLogo() {
			return actionDriver.isDisplayed(orangeHRMLogo);
		}
		
		//Method to perform logout operation 
		public void logout() {
			actionDriver.click(userIDButton);
			actionDriver.click(logOutButton);
		}

	}


