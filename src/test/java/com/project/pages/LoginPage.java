package com.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;


	private By usernameInput = By.id("user-name");
	private By passwordInput = By.id("password");
	private By loginButton = By.id("login-button");
	private By errorMessage = By.cssSelector("h3[data-test='error']");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
	}
	public void enterUsername(String username) throws InterruptedException {
		driver.findElement(usernameInput).clear();
		driver.findElement(usernameInput).sendKeys(username);
	}
	public void enterPassword(String password) {
		driver.findElement(passwordInput).clear();
		driver.findElement(passwordInput).sendKeys(password);
	}
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
	public String getErrorMessage() {
		try {
			return driver.findElement(errorMessage).getText();
		} catch(Exception e){
			return "";
		}
		
		
	}

}
