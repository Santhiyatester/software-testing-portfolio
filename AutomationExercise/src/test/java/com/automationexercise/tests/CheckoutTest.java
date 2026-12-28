package com.automationexercise.tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.CheckOutPage;
import com.automationexercise.pages.PaymentPage;
import com.automationexercise.pages.ProductsPage;
import com.automationexercise.pages.SignupLoginpage;

public class CheckoutTest extends BaseTest {
	@BeforeMethod
	public void prepareCheckout() {

	    SignupLoginpage login = new SignupLoginpage(driver);
	    ProductsPage products = new ProductsPage(driver);
	    CartPage cartPage = new CartPage(driver);
	    // Login
	    login.clickSignupLogin();
	    login.enterRegisteredEmail("santhiya.tester26@gmail.com");
	    login.enterPassword("Test@12345");
	    login.clickLoginBtn();
	    
	    cartPage.clickCartLink();
	    cartPage.clearCart();

	    // Navigate to Products
	    products.clickProductNav();
	    System.out.println("Product cards found: " + products.getProductCards().size());

	    // Add a product to cart
	    WebElement selectedProduct = products.getProductCards().get(0);
	    products.clickAddToCart(selectedProduct);

	    Assert.assertTrue(products.isAddedToCartMessageDisplayed(),
	            "Product was not added to cart during Checkout setup");

	    // Open Cart
	}
	
	@Test
	public void verifyCheckoutPageNavigation() {
		ProductsPage products = new ProductsPage(driver);
		CartPage cartPage = new CartPage(driver);
		CheckOutPage checkoutPage = new CheckOutPage(driver);
		
		products.clickViewCart();
	    cartPage.clickProceedToCheckout();
	    
		Assert.assertEquals(checkoutPage.getActiveBreadCrumb().trim(), "Checkout", "User was not navigated to checkout");
		// Clear existing cart
	}
	
	@Test
	public void verifyDeliveryAndBillingAddress() {
		ProductsPage products = new ProductsPage(driver);
		CartPage cartPage = new CartPage(driver);
		CheckOutPage checkoutPage = new CheckOutPage(driver);
		
		products.clickViewCart();
	    cartPage.clickProceedToCheckout();
	    
		Assert.assertEquals(checkoutPage.getDeliveryAddressHeading().trim(), "YOUR  delivery address",
				"Delivery Address heading is incorrect");
		Assert.assertEquals(checkoutPage.getBillingAddressHeading().trim(), "YOUR  billing address",
				"Billing Address heading is incorrect");
		Assert.assertFalse(checkoutPage.getDeliveryAddressDetails().isEmpty(), "Delivery Address details are empty");
		Assert.assertFalse(checkoutPage.getBillingAddressDetails().isEmpty(), "Billing Address details are empty");
		// Clear existing cart
	    
	}
	
	@Test
	public void verifyOrderTotalAmount() {
		ProductsPage products = new ProductsPage(driver);
		CartPage cartPage = new CartPage(driver);
		CheckOutPage checkoutPage = new CheckOutPage(driver);
		products.clickContinueShopping();
		WebElement selectedProduct = products.getProductCards().get(1);
		
	    products.clickAddToCart(selectedProduct);
	    products.clickViewCart();
	    
	    cartPage.clickProceedToCheckout();
	    
	    int expectedTotal = checkoutPage.calculateExpectedTotal();
	    String actualTotalText = checkoutPage.getOrderTotalAmount();
	    int actualTotal = Integer.parseInt(actualTotalText.replace("Rs. ", ""));
	    Assert.assertEquals(actualTotal, expectedTotal, "order Total amount is incorrect");
	}
	
	@Test
	public void verifyPlaceOrderNavigation() {
		ProductsPage products = new ProductsPage(driver);
	    CartPage cartPage = new CartPage(driver);
	    CheckOutPage checkoutPage = new CheckOutPage(driver);
	    PaymentPage paymentPage = new PaymentPage(driver);

	    products.clickViewCart();
	    cartPage.clickProceedToCheckout();

	    checkoutPage.clickPlaceOrder();

	    Assert.assertEquals(paymentPage.getActiveBreadCrumb().trim(),
	            "Payment", "User was not navigated to Payment page");
	}
}
