package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.automationexercise.testdata.TestData;
import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.SignupLoginpage;
import com.automationexercise.pages.HomePage;

public class LoginTest extends BaseTest {
	//positive
	@Test(dependsOnGroups ="signup")
	public void verifyValidLogin(){
		SignupLoginpage loginSection = new SignupLoginpage(driver);
		HomePage homePage = new HomePage(driver);
		
		loginSection.clickSignupLogin();
		
		Assert.assertTrue(loginSection.isLoginToYourAccountDisplayed(), 
				"Login heading is not displayed");
		
		
		loginSection.enterRegisteredEmail(TestData.EMAIL);
		loginSection.enterPassword(TestData.PASSWORD);
		loginSection.clickLoginBtn();
		Assert.assertTrue(homePage.isLoggedInUserDisplayed(), 
				"User login was unsuccessful");
		
	}
	
	//Negative
	@Test(dependsOnGroups = "signup")
	public void verifyLoginWithIncorrectPassword() {
		SignupLoginpage loginSection = new SignupLoginpage(driver);
		loginSection.clickSignupLogin();
		loginSection.enterRegisteredEmail(TestData.EMAIL);
		loginSection.enterPassword("wrongpass");
		loginSection.clickLoginBtn();
		Assert.assertTrue(loginSection.isLoginErrorMessageDisplayed(),
				"Login error message was not displayed");
	}
	@Test
	public void verifyLoginWithUnregisteredEmail() {
		SignupLoginpage loginSection = new SignupLoginpage(driver);
		loginSection.clickSignupLogin();
		loginSection.enterRegisteredEmail("frunch" + System.currentTimeMillis() + "@gmail.com");
		loginSection.enterPassword(TestData.PASSWORD);
		loginSection.clickLoginBtn();
		Assert.assertTrue(loginSection.isLoginErrorMessageDisplayed(),
				"Login error message was not displayed");
	}
	
	@Test
	public void verifyLoginWithInvalidEmail() {
		SignupLoginpage loginSection = new SignupLoginpage(driver);
		loginSection.clickSignupLogin();
		loginSection.enterRegisteredEmail("zoe" + System.currentTimeMillis() + "gmail.com");
		loginSection.enterPassword(TestData.PASSWORD);
		loginSection.clickLoginBtn();
		Assert.assertFalse(loginSection.isLoginEmailFieldValid(), 
				"Browser should reject an invalid email format");
	}
	
}
