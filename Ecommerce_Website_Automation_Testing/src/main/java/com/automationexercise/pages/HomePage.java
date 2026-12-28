package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.utils.WaitUtils;

public class HomePage {
	WebDriver driver;
	private WaitUtils waitUtils;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtils(driver);
	}
	//Locator
	By loggedInUser = By.xpath("//li/a[contains(.,'Logged in as')]");
	By logout = By.linkText("Logout");
	By accountDeleted = By.linkText("Delete Account");
	
	
	
	
	//Action
	public String getHomePageUrl() {
		String actualUrl = driver.getCurrentUrl();
		return actualUrl;
	}
	public boolean isLoggedInUserDisplayed() {
		waitUtils.waitForElementVisible(loggedInUser);
		return driver.findElement(loggedInUser).isDisplayed();
	}
	public void clickLogoutBtn() {
		waitUtils.waitForElementVisible(logout);
		driver.findElement(logout).click();
	}
	public void clickDeleteAccount() {
		waitUtils.waitForElementVisible(accountDeleted);
		driver.findElement(accountDeleted).click();
	}
}
