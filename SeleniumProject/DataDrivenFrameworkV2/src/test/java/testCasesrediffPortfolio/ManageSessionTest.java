package testCasesrediffPortfolio;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import keywords.ApplicationKeywords;
import testbase.BaseTest;

public class ManageSessionTest extends BaseTest {

	@Test
	public void doLogin() {

		//System.out.println("Login Application .....");
		app.logInfo( "Login Application .....");
		//Every Time a Same object is created that way we create a common Pakage called testbase
		//ApplicationKeywords app = new ApplicationKeywords();
		
//		app.openBrowser("browser_name");
//		app.openURL("https://money.rediff.com/");
//		app.click("Sign In");
//		app.type("useremail","aniketlad92200@rediffmail.com");
//		app.type("userpass","Test@123");
//		app.enterCapcha("captcha");
//		app.clickButton("loginSubmit");
		
		
		app.openBrowser("browser_name");
		app.openURL("URL");
		//Failure
	//	app.reportFailure("Unable to Open URL ....");
		app.click("signIn_linkText");
		app.type("userName_id", "aniketlad92200@gmail.com");
	//	app.reportFailure("Unable to Click Submit button ...", true);
		app.type("password_xpath", "Test@1234");
		app.enterCapcha("captcha_css");
		app.clickButton("loginSubmit");
		app.reportAll();
		
	}

	@Test
	public void doLogOut() {

		System.out.println(" LogOut Application .....");
		//Every Time a Same object is created that way we create a common Pakage called testbase
		//ApplicationKeywords app = new ApplicationKeywords();
	}
}
