package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.ContactPage;
import com.automationexercise.testdata.TestData;

public class ContactTest extends BaseTest {
	@Test
	public void verifyContactWithValidDetails() {
		ContactPage contact = new ContactPage(driver);
		contact.clickContactUs();
		Assert.assertTrue(contact.isContactUsHeadingDisplayed(),
				"Contact heading was not displayed");
		contact.enterContactName(TestData.NAME);
		contact.enterContactEmail(TestData.EMAIL);
		contact.enterContactSubject("no Subject");
		contact.enterContactMessage("message");
		String filePath = System.getProperty("user.dir") + 
				"/src/test/resources/testdata/testfile.txt";
		contact.uploadfile(filePath);
		contact.clickSubmitBtn();
		contact.acceptConfirmationAlert();
		String actualMessage = contact.getSuccessMessage();
		System.out.println("Success Message: " + actualMessage);
		Assert.assertEquals(
		        contact.getSuccessMessage(),
		        "Success! Your details have been submitted successfully.",
		        "Incorrect success message displayed"
		);	
	}
	
	//Negative
	@Test
	public void verifyContactWithEmptyEmail() {
		ContactPage contact = new ContactPage(driver);
		contact.clickContactUs();
		contact.enterContactName(TestData.NAME);
		contact.enterContactSubject("subject");
		contact.enterContactMessage("Message");
		contact.clickSubmitBtn();
		Assert.assertFalse(contact.isContactEmailValid(),
				"Email field should be invalid when left empty");
	}
	
	@Test
	public void verifyContactWithinvalidEmail(){
		ContactPage contact = new ContactPage(driver);
		contact.clickContactUs();
		contact.enterContactEmail("san.gmail.com");
		contact.clickSubmitBtn();
		Assert.assertFalse(contact.isContactEmailValid(), 
				"Email field should be invalid for an incorrect email format");
		Assert.assertTrue(
		        contact.isContactUsHeadingDisplayed(),
		        "Contact Us page should remain displayed when email is invalid"
		);
		
	}
}
