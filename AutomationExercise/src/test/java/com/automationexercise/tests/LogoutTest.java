package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.SignupLoginpage;
import com.automationexercise.testdata.TestData;

public class LogoutTest extends BaseTest {
	
	//Positive
	@Test(dependsOnGroups ="signup")
	public void verifyLogout() {
		SignupLoginpage loginSection = new SignupLoginpage(driver);
		HomePage homePage = new HomePage(driver);
		loginSection.clickSignupLogin();
		loginSection.enterRegisteredEmail(TestData.EMAIL);
		loginSection.enterPassword(TestData.PASSWORD);
		loginSection.clickLoginBtn();
		Assert.assertTrue(homePage.isLoggedInUserDisplayed(),
				"login was not successful");
		homePage.clickLogoutBtn();
		Assert.assertTrue(loginSection.isNewUserSignupDisplayed(),
				"New User Signup heading was not displayed");
		
	}
}
