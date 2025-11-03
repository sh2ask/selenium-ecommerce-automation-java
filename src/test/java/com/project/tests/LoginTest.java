package com.project.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.project.base.BaseTest;
import com.project.pages.InventoryPage;
import com.project.pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	public void validLoginShouldSucceed() throws InterruptedException {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickLogin();


		InventoryPage inventoryPage = new InventoryPage(driver);
		String title = inventoryPage.getTitle();
		Assert.assertEquals(title, "Products", "Inventory page title should be 'Products'");
	}
	@Test
	public void invalidLoginShowError() throws InterruptedException {
	LoginPage loginPage = new LoginPage(driver);
	loginPage.enterUsername("wrong_user");
	loginPage.enterPassword("wrong_pass");
	loginPage.clickLogin();


	String error = loginPage.getErrorMessage();
	Assert.assertTrue(error.contains("Username and password do not match" ) || !error.isEmpty(), "Expected an error message on invalid login");
	}

}
