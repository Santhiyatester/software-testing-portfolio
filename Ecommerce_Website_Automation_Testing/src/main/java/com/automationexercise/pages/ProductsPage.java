
package com.automationexercise.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.automationexercise.utils.WaitUtils;

public class ProductsPage {

    WebDriver driver;
    private WaitUtils waitUtils;
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Locators

    By productNav = By.cssSelector("a[href='/products']");
    By allProductsHeading = By.xpath("//h2[text()='All Products']");
    By searchProductsInput = By.id("search_product");
    By searchButton = By.id("submit_search");
    By searchedProductsHeading = By.xpath("//h2[text()='Searched Products']");
    By productCards = By.cssSelector(".features_items .product-image-wrapper");
    By addToCart = By.cssSelector(".productinfo a.add-to-cart");
    By addedToCartMessage = By.xpath("//h4[text()='Added!']");
    By viewCartLink = By.cssSelector(".modal-body a[href='/view_cart']");
    By continueShoppingButton = By.xpath("//button[text()='Continue Shopping']");
    By viewProduct = By.cssSelector(".choose a[href^='/product_details/']");

    // Category Locators

    By womenCategory = By.cssSelector("a[href='#Women']");
    By menCategory = By.cssSelector("a[href='#Men']");
    By kidsCategory = By.cssSelector("a[href='#Kids']");

    By womenSubCategories = By.cssSelector("#Women li a");
    By menSubCategories = By.cssSelector("#Men li a");
    By kidsSubCategories = By.cssSelector("#Kids li a");
    By categoryProductHeading = By.cssSelector(".features_items > h2.title");

    // Brand Locators

    By brandLinks = By.cssSelector(".brands-name a");
    By brandProductsHeading = By.cssSelector("h2.title.text-center:has(a[href='#'])");

    // Actions

    public void clickProductNav() {
    	waitUtils.waitForElementVisible(productNav);
        driver.findElement(productNav).click();
    }

    
    public void clickViewProduct() {
        driver.findElement(viewProduct).click();
    }
    //searched action 
    public void enterSearchProduct(String productName) {
        WebElement searchField = driver.findElement(searchProductsInput);
        searchField.clear();
        searchField.sendKeys(productName);
    }

    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }
    
    public boolean areNoProductsDisplayed() {
        return driver.findElements(productCards).isEmpty();
    }
    public boolean areProductsDisplayed() {
        return !driver.findElements(productCards).isEmpty();
    }
 
    public boolean isProductDisplayed(String productName) {
        By searchedProduct = By.xpath("//div[contains(@class,'productinfo')]//p[text()='"
                + productName + "']");
        waitUtils.waitForElementVisible(searchedProduct);
        return driver.findElement(searchedProduct).isDisplayed();
    }
    
    //Add to cart
   public String getProductName(WebElement product) {
	   return product.findElement(By.cssSelector(".productinfo p")).getText().trim();
   }
   public String getProductPrice(WebElement product) {
	    return product.findElement(By.cssSelector(".productinfo h2")).getText().trim();
	}
   public void clickAddToCart(WebElement product) {
	    WebElement addToCartButton = product.findElement(addToCart);
	    waitUtils.waitForElementClickable(addToCartButton);
	    addToCartButton.click();
	}
   
   public boolean isAddedToCartMessageDisplayed() {
	    waitUtils.waitForElementVisible(addedToCartMessage);
	    return driver.findElement(addedToCartMessage).isDisplayed();
	}

	public void clickViewCart() {
	    waitUtils.waitForElementVisible(viewCartLink);
	    driver.findElement(viewCartLink).click();
	}
	public void clickContinueShopping() {
	    waitUtils.waitForElementClickable(continueShoppingButton);
	    driver.findElement(continueShoppingButton).click();
	}

    // Category Actions

    public void clickWomenCategory() {
        driver.findElement(womenCategory).click();
    }

    public void clickMenCategory() {
        driver.findElement(menCategory).click();
    }

    public void clickKidsCategory() {
        driver.findElement(kidsCategory).click();
    }

    public List<WebElement> getWomenSubCategories() {
        return driver.findElements(womenSubCategories);
    }
    public void clickWomenSubCategory(String categoryName) {
    	for(WebElement category : getWomenSubCategories()) {
    		if(category.getText().trim().equals(categoryName)) {
    			waitUtils.waitForElementVisible((By.linkText(categoryName)));
    			category.click();
    			return;
    		}
    	}
    	throw new RuntimeException("Women Subcategory not found: " + categoryName);
    }

    public List<WebElement> getMenSubCategories() {
        return driver.findElements(menSubCategories);
    }

    public List<WebElement> getKidsSubCategories() {
        return driver.findElements(kidsSubCategories);
    }

    // Brand Actions

    public List<WebElement> getBrandLinks() {
        return driver.findElements(brandLinks);
    }

    public String getBrandName(WebElement brand) {
        return brand.getText().replaceAll("\\(\\d+\\)", "").trim();
    }

    public String getBrandProductCount(WebElement brand) {
        return brand.findElement(By.tagName("span")).getText();
    }

    public void printAllBrandDetails() {
        List<WebElement> brands = getBrandLinks();

        for (WebElement brand : brands) {
            System.out.println("Brand: " + getBrandName(brand));
            System.out.println("Product Count: " + getBrandProductCount(brand));
            System.out.println("----------------------");
        }
    }

    public void clickBrand(WebElement brand) {
        brand.click();
    }

    // Verification / Data Retrieval

    public boolean isAllProductHeadingDisplayed() {
    	waitUtils.waitForElementVisible(allProductsHeading);
        return driver.findElement(allProductsHeading).isDisplayed();
    }

    public boolean isSearchedProductHeadingDisplayed() {
    	waitUtils.waitForElementVisible(searchedProductsHeading);
        return driver.findElement(searchedProductsHeading).isDisplayed();
    }

    public String getBrandProductsHeading() {
    	waitUtils.waitForElementVisible(brandProductsHeading);
        return driver.findElement(brandProductsHeading).getText();
    }
    public String getCategoryProductsHeading() {
    	waitUtils.waitForElementVisible(categoryProductHeading);
    	return driver.findElement(categoryProductHeading).getText();
    }
    public List<WebElement> getProductCards() {
        return driver.findElements(productCards);
    }
    
    
}
