
package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import com.automationexercise.utils.WaitUtils;

public class SignupLoginpage {

    WebDriver driver;

    private WaitUtils waitUtils;

    public SignupLoginpage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Locators Signup

    By signupLoginLink = By.linkText("Signup / Login");
    By newUserSignupHeading = By.xpath("//h2[text()='New User Signup!']");
    By nameField = By.name("name");
    By emailField = By.xpath("//input[@data-qa='signup-email']");
    By submitButton = By.xpath("//button[@data-qa='signup-button']");

    // Negative

    By signupErrorMessage = By.xpath("//form[@action='/signup']//p[text()='Email Address already exist!']");

    // Locators Login

    By loginHeading = By.xpath("//h2[text()='Login to your account']");
    By loginemailfield = By.xpath("//input[@data-qa = 'login-email']");
    By loginPasswordfield = By.xpath("//input[@data-qa = 'login-password']");
    By loginBtn = By.xpath("//button[@data-qa = 'login-button']");

    // Negative

    By loginErrorMessage = By.xpath("//p[text()='Your email or password is incorrect!']");

    // Action Signup

    public void clickSignupLogin() {
        waitUtils.waitForElementClickable(signupLoginLink);
        driver.findElement(signupLoginLink).click();
    }

    public boolean isNewUserSignupDisplayed() {
        waitUtils.waitForElementVisible(newUserSignupHeading);
        return driver.findElement(newUserSignupHeading).isDisplayed();
    }

    public void enterName(String name) {
        waitUtils.waitForElementVisible(nameField);
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        waitUtils.waitForElementVisible(emailField);
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickSignupButton() {
        waitUtils.waitForElementVisible(submitButton);
        driver.findElement(submitButton).click();
    }

    // Negative

    public boolean isSignupErrorMessageDisplayed() {
        waitUtils.waitForElementVisible(signupErrorMessage);
        return driver.findElement(signupErrorMessage).isDisplayed();
    }

    public boolean isNameFieldValid() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (boolean) js.executeScript(
                "return arguments[0].checkValidity();",
                driver.findElement(nameField));
    }

    public boolean isEmailFieldValid() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (boolean) js.executeScript(
                "return arguments[0].checkValidity();",
                driver.findElement(emailField));
    }

    // Action Login

    public boolean isLoginToYourAccountDisplayed() {
        waitUtils.waitForElementVisible(loginHeading);
        return driver.findElement(loginHeading).isDisplayed();
    }

    public void enterRegisteredEmail(String regdEmail) {
        waitUtils.waitForElementVisible(loginemailfield);
        driver.findElement(loginemailfield).sendKeys(regdEmail);
    }

    public void enterPassword(String validpass) {
        waitUtils.waitForElementVisible(loginPasswordfield);
        driver.findElement(loginPasswordfield).sendKeys(validpass);
    }

    public void clickLoginBtn() {
        waitUtils.waitForElementVisible(loginBtn);
        driver.findElement(loginBtn).click();
    }

    // Negative

    public boolean isLoginErrorMessageDisplayed() {
        waitUtils.waitForElementVisible(loginErrorMessage);
        return driver.findElement(loginErrorMessage).isDisplayed();
    }

    public boolean isLoginEmailFieldValid() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (boolean) js.executeScript(
                "return arguments[0].checkValidity();",
                driver.findElement(loginemailfield));
    }
}
