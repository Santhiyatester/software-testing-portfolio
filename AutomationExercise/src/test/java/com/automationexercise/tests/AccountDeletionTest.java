
package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.SignupLoginpage;
import com.automationexercise.pages.AccountInformationPage;
import com.automationexercise.pages.AccountCreatedPage;
import com.automationexercise.pages.AccountDeletedPage;
import com.automationexercise.pages.HomePage;

public class AccountDeletionTest extends BaseTest {

    @Test
    public void verifyAccountDeletion() {

        SignupLoginpage signup = new SignupLoginpage(driver);
        AccountInformationPage accountInfo = new AccountInformationPage(driver);
        AccountCreatedPage accountCreated = new AccountCreatedPage(driver);
        AccountDeletedPage accountDeleted = new AccountDeletedPage(driver);
        HomePage home = new HomePage(driver);

        String email = "delete" + System.currentTimeMillis() + "@example.com";

        // Create a new account
        signup.clickSignupLogin();
        signup.enterName("Test User");
        signup.enterEmail(email);
        signup.clickSignupButton();

        // Enter account information
        accountInfo.selectMr();
        accountInfo.enterPassword("Test@123");
        accountInfo.selectDay("9");
        accountInfo.selectMonth("November");
        accountInfo.selectYear("2004");
        accountInfo.enterFirstName("Test");
        accountInfo.enterLastName("User");
        accountInfo.enterAddress1("Test Address");
        accountInfo.selectCountry("India");
        accountInfo.enterState("Tamil Nadu");
        accountInfo.enterCity("Chennai");
        accountInfo.enterPincode("600001");
        accountInfo.enterMobileNumber("9876543210");

        accountInfo.clickCreateAccountBtn();
        accountCreated.clickContinueBtn();

        // Delete account
        home.clickDeleteAccount();

        // Verify account deletion
        Assert.assertTrue(accountDeleted.isAccountDeletedHeadingDisplayed(),
                "Account deletion confirmation was not displayed");

        accountDeleted.clickDeleteContinueBtn();

        // Verify Home page navigation
        Assert.assertEquals(home.getHomePageUrl(),
                "https://automationexercise.com/",
                "User was not redirected to Home page");
    }
}
