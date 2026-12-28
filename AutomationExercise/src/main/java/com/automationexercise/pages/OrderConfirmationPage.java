package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.utils.WaitUtils;

public class OrderConfirmationPage {
	WebDriver driver;
	private WaitUtils waitUtils;
	public OrderConfirmationPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtils(driver);
	}
	
	//Locator
	By orderPlacedHeading = By.cssSelector("h2[data-qa ='order-placed']");
	By orderConfirmationMsg = By.cssSelector(".col-sm-9.col-sm-offset-1 > p");
	By downloadInVoice = By.linkText("Download Invoice");
	By continueButton = By.cssSelector("[data-qa='continue-button']");
	
	//Action
	public void clickDownloadInvoice() {
		waitUtils.waitForElementClickable(downloadInVoice);
		driver.findElement(downloadInVoice).click();
	}
	public void clickContinueButton() {
		waitUtils.waitForElementClickable(continueButton);
		driver.findElement(continueButton).click();
	}
	
	//Verification
	public boolean isOrderPlacedDisplayed() {
		return driver.findElement(orderPlacedHeading).isDisplayed();
	}
	public String getOrderConfirmationMsg() {
		return driver.findElement(orderConfirmationMsg).getText();
	}
	
}
