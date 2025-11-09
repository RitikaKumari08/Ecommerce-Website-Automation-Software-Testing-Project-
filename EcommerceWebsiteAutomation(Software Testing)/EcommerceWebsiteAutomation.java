package com.selenium.demo;

import java.net.MalformedURLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

@SuppressWarnings("unused")
public class EcommerceWebsiteAutomation{
	
	public static ChromeDriver createDriver() {
        // Automatically setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }
	
	 public static void logStatus(String type, String message, String status) {
	        System.out.println(String.format("%s |  %s  |  %s | %s",
	                String.valueOf(java.time.LocalDateTime.now()), type, message, status));
	 }
	 
	 public static Boolean TestCase01(ChromeDriver driver) throws InterruptedException{
		 Boolean status;
	     logStatus("Start TestCase", "Test Case 1: Verify Login functionality", "DONE");
          
	     LoginPage loginPage = new LoginPage(driver);
	     loginPage.navigateToLoginPage();
	     status = loginPage.PerformLogin("standard_user", "secret_sauce");
	     if (!status) {
	            logStatus("End TestCase", "Test Case 1: Verify Login functionality : ", status ? "PASS" : "FAIL");
	            return false;
	        } else {
	            logStatus("TestCase 1", "Test Case Pass. Login functionality ", "PASS");
	            return true;
	        }
	 }
	 
	 public static Boolean TestCase02(ChromeDriver driver) throws InterruptedException{
		 Boolean status;
		 logStatus("Start TestCase", "Test Case 02: Applying filter functionality", "DONE");
		 ApplyFilter filter = new ApplyFilter(driver);
		 filter.navigateToHomePage();
		 status = filter.PerformFilterAction();
		 
		 if (!status) {
	            logStatus("End TestCase", "Test Case 2: Applying filter functionality : ", status ? "PASS" : "FAIL");
	            return false;
	        } else {
	            logStatus("TestCase 2", "Test Case Pass. Applying filter functionality ", "PASS");
	            return true;
	        }
	 }
	 
	 public static Boolean TestCase03(ChromeDriver driver) throws InterruptedException{
		 Boolean status;
		 logStatus("Start TestCase", "Test Case 03: Add to cart functionality", "DONE");
		 AddToCart cart = new AddToCart(driver);
		 cart.navigateToHomePage();
		 
		 // Add first product
		 boolean status1 = cart.PerformAddToCartFunctionality("Sauce Labs Onesie");
		 // Add second product
		 boolean status2 = cart.PerformAddToCartFunctionality("Sauce Labs Fleece Jacket");
		 
		 status = status1 && status2; // Both should be true
		 
		 if (!status) {
	            logStatus("End TestCase", "Test Case 03: Add to cart functionality : ", status ? "PASS" : "FAIL");
	            return false;
	        } else {
	            logStatus("TestCase 3", "Test Case Pass. Add to cart functionality ", "PASS");
	            return true;
	        }
	 }
	 

	 public static Boolean TestCase04(ChromeDriver driver) throws InterruptedException{
		 Boolean status;
		 logStatus("Start TestCase", "Test Case 04: Checkout functionality", "DONE");
		 CheckoutPage checkout = new CheckoutPage(driver);
		 checkout.navigateToCartPage();
		 status = checkout.PerformCheckoutFunctionality("Chanchal", "Korsewada", "492222");
		 if (!status) {
	            logStatus("End TestCase", "Test Case 04: CheckOut functionality : ", status ? "PASS" : "FAIL");
	            return false;
	        } else {
	            logStatus("TestCase 4", "Test Case Pass. CheckOut functionality ", "PASS");
	            return true;
	        }
	 }
	 
	 public static Boolean TestCase05(ChromeDriver driver) throws InterruptedException{
		 Boolean status;
	     logStatus("Start TestCase", "Test Case 05: Verify Logout functionality", "DONE");
          
	     LogoutPage logoutPage = new LogoutPage(driver);
	     logoutPage.navigateToLogoutPage();
	     status = logoutPage.PerformLogout();
	     if (!status) {
	            logStatus("End TestCase", "Test Case 5: Verify Logout functionality : ", status ? "PASS" : "FAIL");
	            return false;
	        } else {
	            logStatus("TestCase 5", "Test Case Pass. Logout functionality ", "PASS");
	            return true;
	        }
	 }
	 
	 public static void main(String[] args) throws Exception {
		  Boolean status;
		  logStatus("Info", "Starting Ecommerce Automation Test Suite", "IN PROGRESS");
		  
	      ChromeDriver driver = createDriver();
	      
	      try {
		      // Maximize browser window
		      driver.manage().window().maximize();
		      
		      status = TestCase01(driver);
		      System.out.println("Test Case 01 Result: " + status);
		      
		      if (status) {
			      status = TestCase02(driver);
			      System.out.println("Test Case 02 Result: " + status);
		      }
		      
		      if (status) {
			      status = TestCase03(driver);
			      System.out.println("Test Case 03 Result: " + status);
		      }
		      
		      if (status) {
			      status = TestCase04(driver);
			      System.out.println("Test Case 04 Result: " + status);
		      }
		      
		      if (status) {
			      status = TestCase05(driver);
			      System.out.println("Test Case 05 Result: " + status);
		      }
		      
		      logStatus("Info", "Ecommerce Automation Test Suite Completed", "DONE");
		      
	      } catch (Exception e) {
	    	  logStatus("Error", "Test execution failed: " + e.getMessage(), "FAIL");
	    	  e.printStackTrace();
	      } finally {
	    	  // Close the browser
	    	  if (driver != null) {
	    		  driver.quit();
	    	  }
	      }
	  }
}