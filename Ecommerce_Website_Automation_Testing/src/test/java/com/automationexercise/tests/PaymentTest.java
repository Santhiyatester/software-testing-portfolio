package com.automationexercise.tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.CheckOutPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.OrderConfirmationPage;
import com.automationexercise.pages.PaymentPage;
import com.automationexercise.pages.ProductsPage;
import com.automationexercise.pages.SignupLoginpage;

public class PaymentTest extends BaseTest {

    @BeforeMethod
    public void preparePayment() {

        SignupLoginpage login = new SignupLoginpage(driver);
        CartPage cart = new CartPage(driver);
        CheckOutPage checkout = new CheckOutPage(driver);
        ProductsPage products = new ProductsPage(driver);

        // Login using the same registered account as CheckoutTest
        login.clickSignupLogin();
        login.enterRegisteredEmail("santhiya.tester26@gmail.com");
        login.enterPassword("Test@12345");
        login.clickLoginBtn();
        
        WebElement selectedProduct = products.getProductCards().get(0);
	    products.clickAddToCart(selectedProduct);

        // Open existing cart
        cart.clickCartLink();

        // Verify that the cart already contains a product
        Assert.assertFalse(cart.getCartProductRows().isEmpty(),
                "Cart is empty. Cannot proceed with payment.");

        // Navigate to Checkout
        cart.clickProceedToCheckout();

        // Navigate to Payment
        checkout.clickPlaceOrder();
    }

    @Test
    public void verifySuccessfulOrderPlacement() {

        PaymentPage payment = new PaymentPage(driver);
        OrderConfirmationPage confirmation = new OrderConfirmationPage(driver);

        // Verify Payment page
        Assert.assertEquals(payment.getActiveBreadCrumb().trim(),
                "Payment", "User is not on Payment page");

        // Enter card details
        payment.enterCardName("Test User");
        payment.enterCardNumber("4111111111111111");
        payment.enterCVCNumber("123");
        payment.enterExpiryMonth("12");
        payment.enterExpiryYear("2028");

        // Submit payment
        payment.clickPayOrderButton();

        // Verify order confirmation
        Assert.assertTrue(confirmation.isOrderPlacedDisplayed(),
                "Order was not placed successfully");
        
        String expectedMessage = "Congratulations! Your order has been confirmed!";
        String actualMessage = confirmation.getOrderConfirmationMsg();

        Assert.assertEquals(actualMessage, expectedMessage,
                "Order confirmation message is incorrect");
        
    }
    @Test
    public void verifyPaymentWithEmptyCardDetails() {

        PaymentPage payment = new PaymentPage(driver);

        Assert.assertFalse(payment.isPaymentFormValid(),
                "Payment form should not be valid when card details are empty");
    }
    @Test
    public void verifyPaymentWithInvalidCardNumber() {

        PaymentPage payment = new PaymentPage(driver);
        OrderConfirmationPage confirmation = new OrderConfirmationPage(driver);

        // Verify Payment page
        Assert.assertEquals(payment.getActiveBreadCrumb().trim(),
                "Payment", "User is not on Payment page");

        // Enter valid details except card number
        payment.enterCardName("Test User");
        payment.enterCardNumber("ABC123");
        payment.enterCVCNumber("123");
        payment.enterExpiryMonth("12");
        payment.enterExpiryYear("2028");

        // Submit payment
        payment.clickPayOrderButton();

        // Verify whether invalid card number is rejected
        Assert.assertFalse(confirmation.isOrderPlacedDisplayed(),
                "Application accepted an invalid card number");
    }
    
    @Test
    public void verifyContinueButtonNavigationToHomePage() {

        PaymentPage payment = new PaymentPage(driver);
        OrderConfirmationPage confirmation = new OrderConfirmationPage(driver);
        HomePage home = new HomePage(driver);

        // Enter valid payment details
        payment.enterCardName("Test User");
        payment.enterCardNumber("4111111111111111");
        payment.enterCVCNumber("123");
        payment.enterExpiryMonth("12");
        payment.enterExpiryYear("2028");

        // Place order
        payment.clickPayOrderButton();

        // Verify order confirmation
        Assert.assertTrue(confirmation.isOrderPlacedDisplayed(),
                "Order confirmation page was not displayed");

        // Click Continue
        confirmation.clickContinueButton();

        // Verify Home page URL
        Assert.assertEquals(home.getHomePageUrl(),
                "https://automationexercise.com/",
                "User was not redirected to Home page");
    }
}

