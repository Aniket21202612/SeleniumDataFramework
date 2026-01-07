package testCasesrediffPortfolio;

import org.json.simple.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import testbase.BaseTest;

public class ManageStocksTest extends BaseTest{
	
	@Parameters({"action"})
	@Test
	public void modifyStock(String action,ITestContext context) {
		JSONObject data = (JSONObject) context.getAttribute("tetData");
		String companyName = (String) data.get("companyName");
		String modifiedQuantity =(String) data.get("stockQuantity");
		String selectionDate =(String) data.get("selectionDate");
		String stockPrice = (String) data.get("stockPrice");
		
		app.logInfo("Modifying Quantity :" +modifiedQuantity+"of stock ::" + companyName);
		
		int quantityBeforeSelling = app.findCurrentStockQuantity(companyName);
		context.setAttribute("quantityBeforeSelling", quantityBeforeSelling);
		
		app.gotoBuySell(companyName);
		if(action.equals("addStock")) {
			app.selectByVIsibleText("equityaction_id", "Buy");
		}else {
			app.selectByVIsibleText("equityaction_id", "sell");
		}
		
		app.selectDateFromCalender(selectionDate);
		app.type("addstockqty_id", selectionDate);
		app.type("addstockprice_id", stockPrice);
		app.click("buySellStockButton_id");
		app.waitforWebPageToLoad();
		
		app.logInfo("stock ::"+ companyName + " Modified Successfully....");
	}

	
	
	@Parameters({"action"})
	@Test
	public void verifyStockQuantity(String action, ITestContext context) {
		JSONObject data = (JSONObject) context.getAttribute("tetData");
		String companyName = (String) data.get("companyName");
		int ModifiedQuantity =Integer.parseInt((String)data.get("stockQuantity"));
		int expectedModifiedQuantity = 0;
		
		app.logInfo("Verify Stock Quantity After Action :: "+ action);
		int quantity = app.findCurrentStockQuantity(companyName);
		
		int quantityBeforeSelling = (int) context.getAttribute("quantityBeforeSelling");
		
		if(action.equals("sellStock")) {
		expectedModifiedQuantity = quantityBeforeSelling - quantity;
		
		}else if (action.equals("addStock")) {
			expectedModifiedQuantity = quantity - quantityBeforeSelling;
		}
		
		app.logInfo("New Stock Quantity :" +quantity);
		
		if(expectedModifiedQuantity != ModifiedQuantity) {
			app.reportFailure(" Expected Modified Quantity is not Matching",true);
		}
		app.logInfo(" Stock Quantity Changed as per expected :: " + ModifiedQuantity);
		//app.logInfo(companyName+ ":: New Stock Quantity is --" + quantity);
	}
	
	@Parameters({"action"})
	@Test
	public void verifytransactionHistory(String action, ITestContext context) {
		JSONObject data = (JSONObject) context.getAttribute("tetData");
		String companyName = (String) data.get("companyName");
		String modifiedQuantity =(String)data.get("stockQuantity");
		
		app.logInfo("Verify transaction History After Operation ::" +action);
		app.openTransactionHistory(companyName);
		String QuantityDisplayed = app.getText("transactionTable_xpath");
	
		
		if(!modifiedQuantity.equals(QuantityDisplayed)) {
			app.reportFailure("Got changed quantity in transaction history as" + QuantityDisplayed, true);
		}
		
		if(action.equals("sellStock")) {
			QuantityDisplayed = "-" + QuantityDisplayed;
		}
		
		app.logInfo("Got Stock : "+ companyName +"- Available Qiantity = "+ QuantityDisplayed);
	
	}
	
	
	
	@Test
	public void addStockTest(ITestContext context) {
		JSONObject data = (JSONObject) context.getAttribute("tetData");
		String companyName = (String) data.get("companyName");
		String stockQuantity =(String) data.get("stockQuantity");
		String selectionDate =(String) data.get("selectionDate");
		String stockPrice = (String) data.get("stockPrice");
		app.logInfo("Selecting Stocks in Portfolio....");
		
		app.click("addStock_id");
		app.type("addstockname_id", companyName);
		app.wait(2);
		app.clickEnterKey("addstockname_id");
		app.click("stockPurchaseDate");
		app.selectDateFromCalender(selectionDate);
		app.type("buysellqty_id", stockQuantity);
		app.type("buysellprice_id", stockPrice);
		app.click("buySellStockButton_id");
		app.waitforWebPageToLoad();
		
		app.logInfo("stock Added Successfully....");
	}
	@Test
	public void verifyStockIsPresent(ITestContext context) {
		JSONObject data = (JSONObject) context.getAttribute("tetData");
		String companyName = (String) data.get("companyName");
		
		app.logInfo("Verifying Added Stock in Portfolio...");
		
		int rowNum = app.getRowNumWithCellData("stockTable_id", companyName);
				if(rowNum== -1) {
					app.reportFailure(companyName +" is not present in Stock List!!!", true);
				}
		app.logInfo(companyName+ "-- Found in Portfolio Stocks");
	}
	@Test
	public void modifyStockTest() {
		System.out.println("Adding Stocks in Portfolio....");
	}
}
