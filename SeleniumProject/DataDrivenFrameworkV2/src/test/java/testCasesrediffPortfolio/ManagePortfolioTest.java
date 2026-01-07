package testCasesrediffPortfolio;

import org.json.simple.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import testbase.BaseTest;

public class ManagePortfolioTest extends BaseTest{

	@Test
	public void createPortfolio(ITestContext context) {
		//System.out.println(" Creating a Portfolio...");
		//ExtentTest.log(Status.INFO, " Creating a Portfolio...");
		
		//ExtentTest.log(Status.INFO, "Opening a WebSite URL...");
		//app.openURL("URL");
		JSONObject data = (JSONObject) context.getAttribute("tetData");
		String portfolioName = (String) data.get("portfolioName");
//		String portfolioName = "MyPortfolio_123";
		
		app.logInfo("Creating Portfolio...");
		app.click("createPorfolio_id");
		app.clear("portfolioname_id");
		app.type("portfolioname_id", portfolioName);
		app.click("createPortfolioButton_id");
		app.waitforWebPageToLoad();
		app.validateSelectedValueInDropDown("portfolio_dropdown_id", portfolioName);
		
	}
	
	@Test
	public void deletePortfolio(ITestContext context) {
		//System.out.println(" Deleting a Portfolio...");
		
//		String portfolioName = "MyPortfolio_123";
		JSONObject data = (JSONObject) context.getAttribute("tetData");
		String portfolioName = (String) data.get("portfolioName");
		
		app.logInfo("Deleting Portfolio ::" +portfolioName);
		app.selectByVIsibleText("portfolio_dropdown_id", portfolioName);
		app.waitforWebPageToLoad();
		app.click("deletePortfolio_id");
		app.acceptAlert();
		app.waitforWebPageToLoad();
		app.validateSelectedValueNotInDropDown("portfolio_dropdown_id", portfolioName);
	}
	
	@Test
	public void selectPortfolio() {
		String portfolioName = "Portfolio50";
		
		app.logInfo("Selecting PortFolio :: " + portfolioName);
		app.selectByVIsibleText("portfolio_dropdown_id", portfolioName);
		app.waitforWebPageToLoad();
		
	}
}
