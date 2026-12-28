package com.automationexercise.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	private WebDriverWait wait;
	public WaitUtils(WebDriver driver) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	}
	public void waitForElementVisible(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	public void acceptAlert() {
		wait.until(ExpectedConditions.alertIsPresent()).accept();
	}
	public void waitForElementClickable(WebElement element) {
	    wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void waitForElementClickable(By locator) {
	    wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	public void waitForElementVisible(WebElement element) {
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void waitForElementToBeStale(WebElement element) {
	    wait.until(ExpectedConditions.stalenessOf(element));
	}

}
