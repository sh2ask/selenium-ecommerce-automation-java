package com.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
	private WebDriver driver;
	
	private By title = 	By.className("title");
	private By firstAddToCartButton = By.xpath("(//button[contains(text(),'Add to cart')])[1]");
	private By cartBadge = By.className("shopping_cart_badge");
	private By cartLink = By.id("shopping_cart_container");
	
	public InventoryPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public String getTitle() {
		return driver.findElement(title).getText();
	}
	public void addFirstProductToCart() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(firstAddToCartButton).click();
		}
	public String getCartCount() {
		try {
			return driver.findElement(cartBadge).getText();
		} catch(Exception e) {
			return "0";
		}
	}
	public void goToCart() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(cartLink).click();
		}

}
