
/*
 * Test ID	Test scenario	Expected result
	TC001	Verify email field visibility	Email field is displayed
	TC002	Verify Next button visibility	Next button is displayed
	TC003	Verify email entry	Entered email matches expected email
 */
package org.gmailautomation.tests;

import org.gmailautomation.base.BaseTest;
import org.gmailautomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	private LoginPage login;

	@BeforeMethod
	public void initializePage() {

		login = new LoginPage(driver);
	}

	// TC001 - Verify email field visibility

	@Test
	public void verifyEmailField() {

		Assert.assertTrue(login.isEmailFieldDisplayed(), "Email field is not displayed");
	}

	// TC002 - Verify Next button visibility

	@Test
	public void verifyNextButton() {

		Assert.assertTrue(login.isNextButtonDisplayed(), "Next button is not displayed");
	}

	// TC003 - Verify email entry
	@Test
	@Parameters("email")
	public void verifyEmailEntry(String expectedEmail) {

		login.enterEmail(expectedEmail);

		String actualEmail = login.getEnteredEmail();

		Assert.assertEquals(actualEmail, expectedEmail, "Entered email does not match");
	}

}
