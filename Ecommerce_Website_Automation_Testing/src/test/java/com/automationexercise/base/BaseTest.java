
package com.automationexercise.base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup(Method method) {

        System.out.println("\n==================================");
        System.out.println("TEST STARTED");
        System.out.println("Class  : " + method.getDeclaringClass().getSimpleName());
        System.out.println("Method : " + method.getName());
        System.out.println("==================================");

        driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void teardown(ITestResult result) {

        String status;

        if (result.getStatus() == ITestResult.SUCCESS) {
            status = "PASSED";
        } else if (result.getStatus() == ITestResult.FAILURE) {
            status = "FAILED";
        } else {
            status = "SKIPPED";
        }

        System.out.println("\n---------- TEST RESULT ----------");
        System.out.println("Method : " + result.getName());
        System.out.println("Status : " + status);
        System.out.println("---------------------------------\n");

        if (driver != null) {
            driver.quit();
        }
    }
}
