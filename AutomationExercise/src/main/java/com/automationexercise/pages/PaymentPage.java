package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automationexercise.utils.WaitUtils;

public class PaymentPage {
	WebDriver driver;
	private WaitUtils waitUtils;
	public PaymentPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtils(driver);
	}
	//Locators
	By activeBreadcrumb = By.cssSelector(".breadcrumbs .breadcrumb li.active");
	By cardName = By.name("name_on_card");
	By cardNumber = By.name("card_number");
	By cvcNumber = By.name("cvc");
	By expiryMonth = By.name("expiry_month");
	By expiryYear = By.name("expiry_year");
	By payOrderButton = By.cssSelector("[data-qa='pay-button']");
	By paymentForm = By.id("payment-form");
	
	
	//Action 
	public void clickPayOrderButton() {
		waitUtils.waitForElementClickable(payOrderButton);
		driver.findElement(payOrderButton).click();
	}
	
	//Verification
	public String getActiveBreadCrumb() {
		return driver.findElement(activeBreadcrumb).getText();
	}
	public void enterCardName(String crdName) {
		 driver.findElement(cardName).sendKeys(crdName);
	}
	public void enterCardNumber(String cardNum) {
		 driver.findElement(cardNumber).sendKeys(cardNum);
	}
	public void enterCVCNumber(String cvc) {
		 driver.findElement(cvcNumber).sendKeys(cvc);
	}
	public void enterExpiryMonth(String expMonth) {
		driver.findElement(expiryMonth).sendKeys(expMonth);
	}
	public void enterExpiryYear(String expYear) {
		driver.findElement(expiryYear).sendKeys(expYear);
	}
	public boolean isPaymentFormValid() {
		WebElement form = driver.findElement(paymentForm);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return (boolean)js.executeScript(
				"return arguments[0].checkValidity();", form);
	}
	
}
