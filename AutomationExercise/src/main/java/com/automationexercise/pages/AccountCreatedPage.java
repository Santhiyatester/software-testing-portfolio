package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.utils.WaitUtils;

public class AccountCreatedPage {
	WebDriver driver;
	private WaitUtils waitUtils;
	public AccountCreatedPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils=new WaitUtils(driver);
	}
	
	//Locator 
	By accountCreatedHeading = By.cssSelector("[data-qa='account-created']");
	By continueButton = By.cssSelector("[data-qa='continue-button']");
	
	//Action
	public void clickContinueBtn() {
		waitUtils.waitForElementVisible(continueButton);
		driver.findElement(continueButton).click();
	} 
	
	//verification
	public boolean isAccountCreatedDisplayed() {
		waitUtils.waitForElementVisible(accountCreatedHeading);
		return driver.findElement(accountCreatedHeading).isDisplayed();
	}
	
	
}
