
package com.automationexercise.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automationexercise.utils.WaitUtils;

public class CartPage {

    WebDriver driver;
    private WaitUtils waitUtils;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Locator
    By cartLink = By.linkText("Cart");

    // Empty Cart
    By emptyCartMessage = By.cssSelector("#empty_cart b");
    By continueShoppingLink = By.cssSelector("#empty_cart a");
    By activeBreadCrumb = By.cssSelector("#cart_items .breadcrumb li.active");
    By cartTable = By.id("cart_info_table");
    By checkoutSection = By.id("do_action");

    // Cart with Products
    By productRows = By.cssSelector("tr[id^='product-']");
    By removeProduct = By.cssSelector(".cart_quantity_delete");
    
    //Checkout
    By proceedToCheckout = By.cssSelector("#do_action .check_out");

    // Action
    public void clickCartLink() {
    	waitUtils.waitForElementVisible(cartLink);
        driver.findElement(cartLink).click();
    }
    
    public void clickContinueShopping() {
    	waitUtils.waitForElementVisible(continueShoppingLink);
    	driver.findElement(continueShoppingLink).click();
    }
    public void clickRemoveProduct(WebElement product) {
        product.findElement(removeProduct).click();
    }
    
    public void clickProceedToCheckout() {
    	waitUtils.waitForElementVisible(proceedToCheckout);
    	driver.findElement(proceedToCheckout).click();
    }

    // Verification 
    public String getEmptyCartMessage() {
    	waitUtils.waitForElementVisible(emptyCartMessage);
    	return driver.findElement(emptyCartMessage).getText();
    }
    public String getActiveBreadCrumb() {
        return driver.findElement(activeBreadCrumb).getText();
    }

    public boolean isCartTableDisplayed() {
        return driver.findElement(cartTable).isDisplayed();
    }

    public boolean isCheckoutSectionDisplayed() {
        return driver.findElement(checkoutSection).isDisplayed();
    }

    // Get all cart product rows
    public List<WebElement> getCartProductRows() {
        return driver.findElements(productRows);
    }
    public void clearCart() {
        while (!getCartProductRows().isEmpty()) {
            WebElement product = getCartProductRows().get(0);
            clickRemoveProduct(product);
            waitUtils.waitForElementToBeStale(product);
        }
    }

    // Get individual product details
    public String getProductName(WebElement product) {
        return product.findElement(
            By.cssSelector(".cart_description h4 a")).getText();
    }

    public String getProductPrice(WebElement product) {
        return product.findElement(
            By.cssSelector(".cart_price p")
        ).getText().trim();
    }

    public String getProductQuantity(WebElement product) {
        return product.findElement(
            By.cssSelector(".cart_quantity button")).getText();
    }

    public String getProductTotal(WebElement product) {
        return product.findElement(
            By.cssSelector(".cart_total_price")
        ).getText();
    }

    // Print cart product details
    public void printCartProductsDetails() {

        List<WebElement> products = getCartProductRows();

        for (WebElement product : products) {

            System.out.println("Name: " + getProductName(product));
            System.out.println("Price: " + getProductPrice(product));
            System.out.println("Quantity: " + getProductQuantity(product));
            System.out.println("Total: " + getProductTotal(product));

            System.out.println("-----------------------------------");
        }
    }
    
    // is product visible?
    public boolean isProductPresent(String expectedProductName) {
    	for(WebElement product : getCartProductRows()) {
    		String actualProductName = getProductName(product);
    		if(actualProductName.equalsIgnoreCase(expectedProductName.trim())) {
    			return true;
    		}
    	}
    	return false;
    }
    
    //remove expected product
    public void removeProductFromCart(String expectedProductName) {
    	for(WebElement product : getCartProductRows()) {
    		if(getProductName(product).equals(expectedProductName)) {
    			clickRemoveProduct(product);
    			return;
    		}
    	}
    	  throw new RuntimeException(
    	            "Product not found in cart: " + expectedProductName);
    }
    
    
}
