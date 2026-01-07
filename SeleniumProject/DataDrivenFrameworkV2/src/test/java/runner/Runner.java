package runner;

import java.util.ArrayList;
import java.util.List;

public class Runner {

	public static void main(String [] args) {
		TestNGRunner testNG = new TestNGRunner(1);
		testNG.createSuite("Manage Stocks", false);
		testNG.addListeners("listner.MyTestNGListener");
		testNG.addTest("AddStock Test");
		testNG.addTestParameter("action", "addStock");
		
		//Adding doLogin Test Method
		List<String> includeMethods = new ArrayList<String>();
		includeMethods.add("doLogin");
		testNG.addTestClass("testCasesrediffPortfolio.ManageSessionTest", includeMethods);
		
		//Add Select Portfolio Method
		includeMethods = new ArrayList<String>();
		includeMethods.add("selectPortfolio");
		testNG.addTestClass("testCasesrediffPortfolio.ManagePortfolioTest", includeMethods);
		
		//Add "AddStock" Methods
		includeMethods = new ArrayList<String>();
		includeMethods.add("addStockTest");
		includeMethods.add("verifyStockIsPresent");
		includeMethods.add("verifyStockQuantity");
		includeMethods.add("verifytransactionHistory");
		testNG.addTestClass("testCasesrediffPortfolio.ManageStocksTest", includeMethods);
		
		testNG.run();
	}
}
