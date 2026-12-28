package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.ProductsDetailPage;
import com.automationexercise.pages.ProductsPage;

public class ProductTest extends BaseTest {
	@Test
	public void verifyProductsPageNavigation() throws InterruptedException {
		ProductsPage product = new ProductsPage(driver);
		product.clickProductNav();
		Thread.sleep(1000);
		Assert.assertTrue(product.isAllProductHeadingDisplayed(), 
				"All product heading was not displayed");
		
	}
	@Test
	public void verifyProductDetails() throws InterruptedException {
		ProductsPage product = new ProductsPage(driver);
		ProductsDetailPage productDetails = new ProductsDetailPage(driver);
		product.clickProductNav();
		product.clickViewProduct();
		Thread.sleep(2000);
		String actualProductName = productDetails.getProductName();
		Assert.assertEquals(actualProductName,"Blue Top","Product name didn't match");
		String actualProductPrice = productDetails.getProductPrice();
		Assert.assertEquals(actualProductPrice,"Rs. 500", "Product price didn't match");
		
	}
	
	@Test
	public void verifyProductSearchWithValidName() throws InterruptedException {
		ProductsPage product = new ProductsPage(driver);
		product.clickProductNav();
		product.enterSearchProduct("Blue Top");
		product.clickSearchButton();
		Thread.sleep(1000);
		Assert.assertTrue(product.isProductDisplayed("Blue Top"), 
				"Expected product was not displayed in the search result");
	}
	
	@Test
	public void verifyProductSearchWithNonExistingName() {
		ProductsPage product = new ProductsPage(driver);
		product.clickProductNav();
		product.enterSearchProduct("Bangle");
		product.clickSearchButton();
		Assert.assertTrue(product.areNoProductsDisplayed(),"Product cards were displayed for a non-existing search");
	}
	
	@Test
	public void verifyProductsByWomenTopCategory() throws InterruptedException {
		ProductsPage product = new ProductsPage(driver);
		product.clickProductNav();
		product.clickWomenCategory();
		Thread.sleep(1000);
		product.clickWomenSubCategory("TOPS");
		Thread.sleep(1000);
		Assert.assertEquals(product.getCategoryProductsHeading().trim(), 
				"WOMEN - TOPS PRODUCTS","Incorrect category heading displayed");
		Assert.assertTrue(product.areProductsDisplayed(), 
				"No products displayed for Women - Tops category");
	}
	
}
