package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountDeletedPage {
	WebDriver driver;
	public AccountDeletedPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//Locator
	By accountDeletedHeading = By.cssSelector("[data-qa='account-deleted']");
	By deletionContinueBtn = By.cssSelector("[data-qa='continue-button']");
	
	//Action
	public void clickDeleteContinueBtn() {
		driver.findElement(deletionContinueBtn).click();
	}
	//Verification 
	public boolean isAccountDeletedHeadingDisplayed() {
		return driver.findElement(accountDeletedHeading).isDisplayed();
	}
}
