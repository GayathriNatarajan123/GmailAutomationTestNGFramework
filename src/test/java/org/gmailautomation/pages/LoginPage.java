package org.gmailautomation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private WebDriver driver;
	private WebDriverWait wait;

	// 1. Locators
	private By emailField = By.id("identifierId");
	private By nextButton = By.id("identifierNext");

	// 2. Constructor
	public LoginPage(WebDriver driver) {

		this.driver = driver;

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// 3. Page Methods
	public void enterEmail(String email) {

		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));

		element.clear();
		element.sendKeys(email);
	}

	public void clickNext() {

		wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
	}

	public boolean isEmailFieldDisplayed() {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).isDisplayed();
	}

	public boolean isNextButtonDisplayed() {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(nextButton)).isDisplayed();
	}

	public String getEnteredEmail() {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).getDomProperty("value");
	}

}
