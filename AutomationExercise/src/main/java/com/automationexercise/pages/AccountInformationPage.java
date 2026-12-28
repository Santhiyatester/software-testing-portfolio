package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import com.automationexercise.utils.WaitUtils;

public class AccountInformationPage {
	
	WebDriver driver;
	private WaitUtils waitUtils;
	public AccountInformationPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils=new WaitUtils(driver);
	}
	
	//Locator
	By accountInformationHeading = By.xpath("//h2[.//b='Enter Account Information']");
	By mrRadioButton = By.id("id_gender1");
	By mrsRadioButton = By.id("id_gender2");
	By password = By.id("password");
	By dayDropDown =By.id("days");
	By monthDropDown = By.id("months");
	By yearDropDown = By.id("years");
	By newsLetter = By.id("newsletter");
	By offer = By.id("optin");
	By firstName = By.id("first_name");
	By lastName = By.id("last_name");
	By company = By.id("company");
	By address1 = By.id("address1");
	By address2 = By.id("address2");
	By country = By.id("country");
	By state = By.id("state");
	By city = By.id("city");
	By pincode = By.id("zipcode");
	By mobileNumber = By.id("mobile_number");
	By createAccountBtn = By.xpath("//button[@data-qa = 'create-account']");
	
	
	//Action 
	public String getAccountInformationHeading() {
		waitUtils.waitForElementVisible(accountInformationHeading);
	    return driver.findElement(accountInformationHeading).getText();
	}
	public void selectMr() {
		driver.findElement(mrRadioButton).click();
	}
	public void selectMrs() {
		driver.findElement(mrsRadioButton).click();
	}
	public void enterPassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	public void selectDay(String day) {
		Select select = new Select(driver.findElement(dayDropDown));
		select.selectByVisibleText(day);
	}
	public void selectMonth(String month) {
		Select select = new Select(driver.findElement(monthDropDown));
		select.selectByVisibleText(month);
	}
	public void selectYear(String year) {
		Select select = new Select(driver.findElement(yearDropDown));
		select.selectByVisibleText(year);
	}
	public void newsletterCheckbox() {
		driver.findElement(newsLetter).click();
	}
	//verification 
	public boolean isNewsLetterSelected() {
		waitUtils.waitForElementVisible(newsLetter);
		return driver.findElement(newsLetter).isSelected();
	}
	public void offerCheckBox() {
		driver.findElement(offer).click();
	}
	//verification 
	public boolean isOfferSelected() {
		waitUtils.waitForElementVisible(offer);
		return driver.findElement(offer).isSelected();
	}
	public void enterFirstName(String fName) {
		driver.findElement(firstName).sendKeys(fName);
	}
	public void enterLastName(String lName) {
		driver.findElement(lastName).sendKeys(lName);
	}
	public void enterCompanyName(String comp) {
		driver.findElement(company).sendKeys(comp);
	}
	public void enterAddress1(String adrss1) {
		driver.findElement(address1).sendKeys(adrss1);
	}
	public void enterAddress2(String adrss2) {
		driver.findElement(address2).sendKeys(adrss2);
	}
	public void selectCountry(String contry) {
		Select select = new Select(driver.findElement(country));
		select.selectByVisibleText(contry);
	}
	public void enterState(String ste) {
		driver.findElement(state).sendKeys(ste);
	}
	public void enterCity(String cty) {
		driver.findElement(city).sendKeys(cty);
	}
	public void enterPincode(String pinc) {
		driver.findElement(pincode).sendKeys(pinc);
	}
	public void enterMobileNumber(String mobNo) {
		driver.findElement(mobileNumber).sendKeys(mobNo);
	}
	public void clickCreateAccountBtn() {
		waitUtils.waitForElementVisible(createAccountBtn);
		driver.findElement(createAccountBtn).click();
	}
	
}
