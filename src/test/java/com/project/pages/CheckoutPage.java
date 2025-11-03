package com.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	private WebDriver driver;
	
	private By firstName = By.id("first-name");
	private By lastName = By.id("last-name");
	private By postalCode = By.id("postal-code");
	private By continueButton = By.id("continue");
	private By finishButton = By.id("finish");
	private By completeHeader = By.className("complete-header");


	public CheckoutPage(WebDriver driver) {
	this.driver = driver;
	}
	public void enterCheckoutInfo(String fName, String lName, String pCode) {
		driver.findElement(firstName).sendKeys(fName);
		driver.findElement(lastName).sendKeys(lName);
		driver.findElement(postalCode).sendKeys(pCode);
		}
	public void clickContinue() {
		driver.findElement(continueButton).click();
		}
	public void clickFinish() {
		driver.findElement(finishButton).click();
		}
	public String getCompleteHeader() {
		try {
		return driver.findElement(completeHeader).getText();
		} catch (Exception e) {
		return "";
		}
	}

}
