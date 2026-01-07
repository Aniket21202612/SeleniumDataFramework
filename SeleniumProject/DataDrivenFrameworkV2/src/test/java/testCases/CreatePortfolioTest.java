package testCases;

import org.testng.annotations.Test;

import keywords.ApplicationKeywords;
import keywords.GenericKeywords;
import keywords.ValidationKeywords;



@Test

public class CreatePortfolioTest extends ApplicationKeywords {

	/* We are Using Inheritance Method in Project **/
	public void createPortFolioTest() {
		/*
		 * 1. Open Target WebPage
		 * 2.Click on SignIn Button/Link
		 * 3.Enter Login Details
		 * 4.Click on Submit Button
		 * 5.Verify you are on Portfolio Page After login
		 * 6.CLick Create Porfolio name
		 * 8. CLick on Create Portfolio Link
		 * */
		
		ApplicationKeywords app = new ApplicationKeywords();
		app.openBrowser("browser_name");
		app.openURL("https://money.rediff.com/");
		app.click("Sign In");
		app.type("useremail","aniketlad92200@rediffmail.com");
		app.type("userpass","Test@123");
		app.enterCapcha("captcha");
		app.clickButton("loginSubmit");
		app.validateTitle("Sign In to Portfolio - Rediff Moneywiz ultimate Stock Market Portfolio Tracker");
		//app.click();
	}
}
