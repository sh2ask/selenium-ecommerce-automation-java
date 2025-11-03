package com.project.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.project.base.BaseTest;
import com.project.pages.CartPage;
import com.project.pages.CheckoutPage;
import com.project.pages.InventoryPage;
import com.project.pages.LoginPage;

public class CheckoutTest extends BaseTest{
	
	@Test
	public void addToCartAndCheckoutFlow() throws InterruptedException {
	// login
	LoginPage loginPage = new LoginPage(driver);
	loginPage.enterUsername("standard_user");
	loginPage.enterPassword("secret_sauce");
	loginPage.clickLogin();


	// add to cart
	InventoryPage inventoryPage = new InventoryPage(driver);
	inventoryPage.addFirstProductToCart();
	Assert.assertEquals(inventoryPage.getCartCount(), "1", "Cart should have 1 item");
	inventoryPage.goToCart();


	// cart -> checkout
	CartPage cartPage = new CartPage(driver);
	cartPage.clickCheckout();


	// fill checkout
	CheckoutPage checkoutPage = new CheckoutPage(driver);
	Thread.sleep(1000);
	checkoutPage.enterCheckoutInfo("Test", "User", "12345");
	Thread.sleep(2000);
	checkoutPage.clickContinue();
	checkoutPage.clickFinish();
	Thread.sleep(2000);


	String complete = checkoutPage.getCompleteHeader();
	Assert.assertEquals(complete, "Thank you for your order!", "Order should be completed");
	}
}

