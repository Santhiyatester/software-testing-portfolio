package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.automationexercise.testdata.TestData;
import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.SignupLoginpage;
import com.automationexercise.pages.AccountInformationPage;
import com.automationexercise.pages.AccountCreatedPage;
import com.automationexercise.pages.HomePage;

public class SignupTest extends BaseTest{
	//Positive
	@Test(groups = "signup")
	public void verifyNewUserSignup() {
		SignupLoginpage signupPage = new SignupLoginpage(driver);
		AccountInformationPage accountInfo = new AccountInformationPage(driver);
		AccountCreatedPage accountCreated = new AccountCreatedPage(driver);
		HomePage homePage = new HomePage(driver);
		signupPage.clickSignupLogin();
		
		Assert.assertTrue(signupPage.isNewUserSignupDisplayed(), 
		"New user signup heading is not displayed");
		
		String name = TestData.NAME;
		String email = TestData.EMAIL;
		signupPage.enterName(name);
		signupPage.enterEmail(email);
		
		signupPage.clickSignupButton();
		
		Assert.assertEquals(
			    accountInfo.getAccountInformationHeading(),
			    "ENTER ACCOUNT INFORMATION",
			    "Incorrect heading displayed"
			);
		
		accountInfo.selectMrs();
		accountInfo.enterPassword(TestData.PASSWORD);
		accountInfo.selectDay("9");
		accountInfo.selectMonth("November");
		accountInfo.selectYear("2004");
		accountInfo.enterFirstName("kid");
		accountInfo.enterLastName("k");
		accountInfo.enterCompanyName("ABC solution");
		accountInfo.enterAddress1("OM st");
		accountInfo.selectCountry("India");
		accountInfo.enterState("TamilNadu");
		accountInfo.enterCity("chennai");
		accountInfo.enterPincode("623501");
		accountInfo.enterMobileNumber("9274814723");
		accountInfo.clickCreateAccountBtn();
		Assert.assertTrue(accountCreated.isAccountCreatedDisplayed(), 
				"Account was not created successfully");
		accountCreated.clickContinueBtn();
		Assert.assertTrue(homePage.isLoggedInUserDisplayed(), 
				"user is not logged in after signup");
	}
	//Negative
	@Test(dependsOnMethods = "verifyNewUserSignup")
	public void verifySignupWithExistingEmail() {
		SignupLoginpage signupPage = new SignupLoginpage(driver);
		signupPage.clickSignupLogin();
		signupPage.enterName(TestData.NAME);
		signupPage.enterEmail(TestData.EMAIL);
		signupPage.clickSignupButton();
		Assert.assertTrue(signupPage.isSignupErrorMessageDisplayed(), 
				"Existing email error message was not displayed");
		
	}
	
	@Test
	public void verifySignupWithoutEmail() {
		SignupLoginpage signupPage = new SignupLoginpage(driver);
		signupPage.clickSignupLogin();
		signupPage.enterName(TestData.NAME);
		signupPage.clickSignupButton();
		Assert.assertFalse(signupPage.isEmailFieldValid(),
				"Empty email field should be invalid");
	}
	
	@Test
	public void verifySignupWithoutName() {
		SignupLoginpage signupPage = new SignupLoginpage(driver);
		signupPage.clickSignupLogin();
		signupPage.enterEmail(TestData.EMAIL);
		signupPage.clickSignupButton();
		Assert.assertFalse(signupPage.isNameFieldValid(), 
				"Empty name field should be invalid");
	}
}
