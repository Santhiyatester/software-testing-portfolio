package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automationexercise.utils.WaitUtils;

public class ProductsDetailPage {
	WebDriver driver;
	private WaitUtils waitUtils;
	public ProductsDetailPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtils(driver);
	}
	
	//Locator
	By productName = By.cssSelector(".product-information > h2");
	By productPrice = By.cssSelector(".product-information > span > span");
	By quantityField = By.id("quantity");
	By addToCartButton = By.cssSelector("button.cart");
	By productCategory  = By.xpath("//div[@class='product-information']/p[contains(text(),'Category:')]");
	By productCondition = By.xpath("//div[@class = 'product-information']/p[contains(text(),'Condition:')]");
	By productBrand = By.xpath("//div[@class = 'product-information']/p[b[text()='Brand:']]");
	By productAvailability = By.xpath("//div[@class = 'product-information']/p[b[text()='Availability:']]");
	By writeYourReviewHeading = By.linkText("Write Your Review");
	By reviewName = By.cssSelector("#review-form input#name");
	By reviewEmail = By.cssSelector("#review-form input#email");
	By reviewMessage = By.id("review");
	By reviewSubmit = By.id("button-review");
	By reviewSuccessMsg = By.cssSelector("#review-section .alert-success span");
	
	//Action 
	public void clickAddToCartButton() {
		driver.findElement(addToCartButton).click();
	}
	public void clickReviewSubmit() {
		driver.findElement(reviewSubmit).click();
	}
	
	//Verification 
	public String getProductName() {
		waitUtils.waitForElementVisible(productName);
		return driver.findElement(productName).getText().trim();
	}
	public String getProductPrice() {
		waitUtils.waitForElementVisible(productPrice);
		return driver.findElement(productPrice).getText();
	}
	public void enterQuantity(String qty) {
		WebElement quantity = driver.findElement(quantityField);
		quantity.clear();
		quantity.sendKeys(qty);
		
	}
	public String getProductCategory() {
		return driver.findElement(productCategory).getText();
	}
	public String getProductCondition() {
		return driver.findElement(productCondition).getText();
	}
	public String getProductBrand() {
		return driver.findElement(productBrand).getText();
	}
	public String getProductAvailability() {
		return driver.findElement(productAvailability).getText();
	}
	public boolean isWriteYourReviewDisplayed() {
		return driver.findElement(writeYourReviewHeading).isDisplayed();
	}
	public void enterReviewName(String revName) {
		driver.findElement(reviewName).sendKeys(revName);
	}
	public void enterReviewEmail(String revEmail) {
		driver.findElement(reviewEmail).sendKeys(revEmail);
	}
	public void enterReviewMessage(String revMsg) {
		driver.findElement(reviewMessage).sendKeys(revMsg);
	}
	public String getReviewSuccessMsg() {
		return driver.findElement(reviewSuccessMsg).getText();
	}
}
