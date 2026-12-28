package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import com.automationexercise.utils.WaitUtils;

public class ContactPage {
	WebDriver driver;
	private WaitUtils waitUtils;
	public ContactPage(WebDriver driver) {
		this.driver= driver;
		this.waitUtils = new WaitUtils(driver);
		
	}
	
	//Locator 
	By contactUs = By.linkText("Contact us");
	By contactUsHeading = By.xpath("//div[@id='contact-page']/div[@class='bg']//h2");
	By contactName = By.cssSelector("input[data-qa='name']");
	By contactEmail = By.cssSelector("input[data-qa='email']");
	By contactSubject = By.cssSelector("input[data-qa='subject']");
	By contactMessage = By.cssSelector("textarea[data-qa='message']");
	By fileUpload = By.name("upload_file");
	By submitbtn = By.cssSelector("input[data-qa='submit-button']");
	By successMessage = By.cssSelector(".contact-form > .status.alert.alert-success");
	By homeButton = By.cssSelector("#form-section > a.btn-success");
	
	//Action 
	public void clickContactUs() {
		waitUtils.waitForElementVisible(contactUs);
		driver.findElement(contactUs).click();
	}
	public void enterContactName(String contactname) {
		driver.findElement(contactName).sendKeys(contactname);
	}
	public void enterContactEmail(String contactmail) {
		driver.findElement(contactEmail).sendKeys(contactmail);
	}
	public void enterContactSubject(String subject) {
		driver.findElement(contactSubject).sendKeys(subject);
	}
	public void enterContactMessage(String message) {
		driver.findElement(contactMessage).sendKeys(message);
	}
	public void uploadfile(String filePath) {
		driver.findElement(fileUpload).sendKeys(filePath);
	}
	public void clickSubmitBtn() {
		waitUtils.waitForElementVisible(submitbtn);
		driver.findElement(submitbtn).click();
	}
	public void clickHomeButton() {
		waitUtils.waitForElementVisible(homeButton);
		driver.findElement(homeButton).click();
	}
	
	//Verification 
	public boolean isContactUsHeadingDisplayed() {
		waitUtils.waitForElementVisible(contactUsHeading);
		return driver.findElement(contactUsHeading).isDisplayed();
	}
	public void acceptConfirmationAlert() {
		waitUtils.acceptAlert();
	}
	public boolean isSuccessMessageDisplayed() {
		waitUtils.waitForElementVisible(successMessage);
	    return driver.findElement(successMessage).isDisplayed();
	}
	public String getSuccessMessage() {
		waitUtils.waitForElementVisible(successMessage);
		return driver.findElement(successMessage).getText();
	}
	public boolean isContactEmailValid() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return (boolean) js.executeScript("return arguments[0].checkValidity();"
				, driver.findElement(contactEmail));
	}
}
