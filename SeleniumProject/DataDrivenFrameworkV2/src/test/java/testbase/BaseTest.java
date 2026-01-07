package testbase;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import keywords.ApplicationKeywords;
import reports.ExtentManager;
import runner.DataUtil;
import runner.ExcelReader;

public class BaseTest {
	public ApplicationKeywords app;
	public String number;
	public ExtentReports estentreport;
	public ExtentTest ExtentTest;

	@BeforeTest(alwaysRun = true)
	public void beforeTest(ITestContext context) throws FileNotFoundException, IOException, ParseException {
		// System.out.println("***** Before Test ******");
		// single App Object for Single Test
		// Initialize and Share for All the test Cases
		
		//Read Test JSON
		
		String testDataJsonfilePath = context.getCurrentXmlTest().getParameter("testdatajsonfile");
//		String testdataxlsfilePath = context.getCurrentXmlTest().getParameter("testdataxlsfilePath");
		String dataflag =  context.getCurrentXmlTest().getParameter("dataflag");
		int iteration = Integer.parseInt(context.getCurrentXmlTest().getParameter("dataSetID"));
		String sheetName = context.getCurrentXmlTest().getParameter("suiteName");
		//This is for JSON Reader
//		JSONObject data = new DataUtil().getTestData(testDataJsonfilePath, dataflag , iteration);
		
		//This is for Excel Reader
		JSONObject data = new ExcelReader().getTestData(sheetName, dataflag ,testDataJsonfilePath , iteration);
		context.setAttribute("testData", data);
		
		String runMode = (String) data.get("runMode");
		
		app = new ApplicationKeywords();
		context.setAttribute("app", app);

		// Init Reports

		estentreport = ExtentManager.getReports();
		ExtentTest = estentreport.createTest(context.getCurrentXmlTest().getName());
		ExtentTest.log(Status.INFO, "Starting Test :" + context.getCurrentXmlTest().getName());
		
		ExtentTest.log(Status.INFO, "Data :: " + data.toString());
		app.setReport(ExtentTest);
		
		context.setAttribute("estentreport", estentreport);
		context.setAttribute("Test", ExtentTest);
		
		if(!runMode.equalsIgnoreCase("Yes")) {
			ExtentTest.log(Status.SKIP, "RunMode in Test Data is not True");
			throw new SkipException("RunMode in Test Data is not True");
			
		}
		
	}

	@AfterTest
	public void afterTest(ITestContext context) {
		// System.out.println("***** After Test ******");
		app = (ApplicationKeywords) context.getAttribute("app");
		if (app != null) {
			app.quitDriver();
		}

		estentreport = (ExtentReports) context.getAttribute("estentreport");
		if (estentreport != null) {
			estentreport.flush();
		}

	}

	@BeforeMethod(alwaysRun = true)
	public void beforeMethod(ITestContext context) {
		// System.out.println("***** Before Method ******");
		app = (ApplicationKeywords) context.getAttribute("app");
		estentreport = (ExtentReports) context.getAttribute("estentreport");
		ExtentTest = (ExtentTest) context.getAttribute("ExtentTest");

		String criticalFailure = (String) context.getAttribute("isCriticalFailure");
		if(criticalFailure!= null && criticalFailure.equals("true")) {
			app.logSkip("criticalFailure is Previous Test Method");
			throw new SkipException("criticalFailure is Previous Test Method");
		}
		

	}

	@AfterMethod(alwaysRun = true)
	public void afterMethod() {
		app.reportAll();
		System.out.println("***** After Method ******");
	}

}
