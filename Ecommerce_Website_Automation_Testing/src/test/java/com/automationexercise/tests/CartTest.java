package com.automationexercise.tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.ProductsPage;

public class CartTest extends BaseTest {
	@Test
	public void verifyProductAddedToCart() {
		ProductsPage product = new ProductsPage(driver);
		CartPage cart = new CartPage(driver);
		product.clickProductNav();
		List<WebElement> productCards = product.getProductCards();
		Assert.assertFalse(productCards.isEmpty(), "No product are displayed");
		WebElement selectedCard= productCards.get(0);
		String expectedProductName = product.getProductName(selectedCard);
		product.clickAddToCart(selectedCard);
		Assert.assertTrue(product.isAddedToCartMessageDisplayed(), 
				"Added to cart confirmation was not displayed");
		product.clickViewCart();
		Assert.assertTrue(cart.isProductPresent(expectedProductName), 
				"Selected product was not found in the cart");
	}
	
	@Test
	public void verifyProductDetailsInCart() {
		ProductsPage product = new ProductsPage(driver);
		CartPage cart = new CartPage(driver);
		product.clickProductNav();
		
		List<WebElement> productCards = product.getProductCards();
		Assert.assertFalse(productCards.isEmpty(), "No product are displayed");
		WebElement selectedCard= productCards.get(0);
		
		String expectedProductName = product.getProductName(selectedCard).trim();
	    String expectedProductPrice = product.getProductPrice(selectedCard).trim();
		product.clickAddToCart(selectedCard);
		
		Assert.assertTrue(product.isAddedToCartMessageDisplayed(), 
				"Added to cart confirmation was not displayed");
		product.clickViewCart();
		
		List<WebElement> cartProducts= cart.getCartProductRows();
		Assert.assertFalse(cartProducts.isEmpty(), "no products are displayed");
		
		WebElement cartProduct = cartProducts.get(0);
		
		Assert.assertEquals(cart.getProductName(cartProduct), 
				expectedProductName,"Product Name mismatch");
		
		Assert.assertEquals(cart.getProductPrice(cartProduct), 
				expectedProductPrice,"Product Price mismatch");
		
		Assert.assertEquals(
	            cart.getProductQuantity(cartProduct),
	            "1","Default product quantity is incorrect");

	}
	
	@Test
	public void verifyProductRemovalFromCart() throws InterruptedException {
		ProductsPage product = new ProductsPage(driver);
		CartPage cart = new CartPage(driver);
		product.clickProductNav();
		
		List<WebElement> productCards = product.getProductCards();
		Assert.assertFalse(productCards.isEmpty(), "No product are displayed");
		WebElement selectedCard= productCards.get(0);
		
		String expectedProductName = product.getProductName(selectedCard).trim();
		
		product.clickAddToCart(selectedCard);
		
		Assert.assertTrue(product.isAddedToCartMessageDisplayed(), 
				"Added to cart confirmation was not displayed");
		product.clickViewCart();
		cart.removeProductFromCart(expectedProductName);
		Thread.sleep(1000);
		Assert.assertFalse(cart.isProductPresent(expectedProductName), "Product was not removed from cart");
	}
	
	@Test
	public void verifyEmptyCart() {
	    CartPage cart = new CartPage(driver);
	    cart.clickCartLink();
	    Assert.assertTrue(cart.getCartProductRows().isEmpty(),
	            "Cart should be empty, but products are displayed");
	    Assert.assertEquals(
	            cart.getEmptyCartMessage().trim(),"Cart is empty!",
	            "Empty cart message is incorrect");
	}
}
