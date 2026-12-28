package com.automationexercise.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automationexercise.utils.WaitUtils;

public class CheckOutPage {

    WebDriver driver;
    private WaitUtils waitUtils;

    public CheckOutPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Locators

    // Checkout Breadcrumb
    By activeBreadCrumb = By.cssSelector(
        ".breadcrumbs .breadcrumb li.active");

    // Delivery and Billing Address
    By deliveryAddressHeading = By.cssSelector(
        "#address_delivery h3.page-subheading");
    By billingAddressHeading = By.cssSelector(
        "#address_invoice h3.page-subheading");
    
    By deliveryAddressDetails = By.id("address_delivery");
    By billingAddressDetails = By.id("address_invoice");

    // Review Your Order
    By reviewOrderHeading = By.cssSelector(
        ".step-one h2.heading");

    // Product Rows
    By productRows = By.cssSelector(
        "#cart_info tbody tr[id^='product-']");

    // Order Total Amount
    By orderTotalAmount = By.cssSelector(
        "#cart_info tbody tr:last-child td:last-child .cart_total_price");
    
    //Place Order
    By placeOrderButton = By.linkText("Place Order");

    // Methods

    // Get Active Breadcrumb
    public String getActiveBreadCrumb() {
        return driver.findElement(activeBreadCrumb).getText();
    }

    // Get Delivery Address Heading
    public String getDeliveryAddressHeading() {
        return driver.findElement(deliveryAddressHeading).getText();
    }

    // Get Billing Address Heading
    public String getBillingAddressHeading() {
        return driver.findElement(billingAddressHeading).getText();
    }
    
    public String getDeliveryAddressDetails() {
        return driver.findElement(deliveryAddressDetails).getText().trim();
    }

    public String getBillingAddressDetails() {
        return driver.findElement(billingAddressDetails).getText().trim();
    }

    // Get Review Order Heading
    public String getReviewOrderHeading() {
        return driver.findElement(reviewOrderHeading).getText();
    }

    // Get All Product Rows
    public List<WebElement> getProductRows() {
        return driver.findElements(productRows);
    }

    // Get Product Name
    public String getProductName(WebElement product) {
        return product.findElement(
            By.cssSelector(".cart_description h4 a")
        ).getText();
    }

    // Get Product Price
    public String getProductPrice(WebElement product) {
        return product.findElement(By.cssSelector(".cart_price p")).getText();
    }

    // Get Product Quantity
    public String getProductQuantity(WebElement product) {
        return product.findElement(By.cssSelector(".cart_quantity button")).getText();
    }

    // Get Product Total
    public String getProductTotal(WebElement product) {
        return product.findElement(By.cssSelector(".cart_total_price")).getText();
    }

    // Print Order Details
    public void printOrderDetails() {

        List<WebElement> products = getProductRows();

        for (WebElement product : products) {

            System.out.println("Name: " + getProductName(product));
            System.out.println("Price: " + getProductPrice(product));
            System.out.println("Quantity: " + getProductQuantity(product));
            System.out.println("Total: " + getProductTotal(product));

            System.out.println("-----------------------------------");
        }
    }

    // Get Order Total Amount
    public String getOrderTotalAmount() {
        return driver.findElement(orderTotalAmount).getText();
    }

    // Calculate Expected Total
    public int calculateExpectedTotal() {

        int expectedTotal = 0;

        List<WebElement> products = getProductRows();

        for (WebElement product : products) {

            String totalText = getProductTotal(product);

            int productTotal = Integer.parseInt(
                totalText.replace("Rs. ", ""));

            expectedTotal = expectedTotal + productTotal;
        }

        return expectedTotal;
    }
    
    // Click place order
    public void clickPlaceOrder() {
    	driver.findElement(placeOrderButton).click();
    }
    
}