package runner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlInclude;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlSuite.ParallelMode;
import org.testng.xml.XmlTest;

public class TestNGRunner {

	/*
	 * TestNG -- Object of Complete TestNG
	 * XmlSuite -- Single Test Suite
	 *List<XmlSuite> -- List of All Test Suites
	 *XmlTest -- test with in the Suite
	 *List<XmlTest> -- All tests under in single suite
	 *Map<String , String> -- Test Parameters
	 * XmlClass -- Single test Class
	 *List<XmlClass> -- All test Classes with in Single Test Case
	 */
	
	TestNG testNg;
	XmlSuite suite;
	List<XmlSuite> allSuites;
	XmlTest test;
	List<XmlTest> allTests;
	Map<String , String> testParameters;
//	XmlClass testClass;
	List<XmlClass> testClasses;
	
	public TestNGRunner(int suiteThreadPoolSize) {
		testNg = new TestNG();
		allSuites = new ArrayList<XmlSuite>();
		testNg.setSuiteThreadPoolSize(suiteThreadPoolSize);
		testNg.setXmlSuites(allSuites);
	}
	
	public void run() {
		testNg.run();
	}
	public void addListeners(String listnerFile) {
		suite.addListener(listnerFile);
	}
	public void addTestClass(String className , List<String> includedMethodNames) {
		XmlClass testClass = new XmlClass(className);
		
		//Add test Methods
		List<XmlInclude> classMethods = new ArrayList<XmlInclude>();
		
		int priority = 1 ;
		for(String methodName : includedMethodNames) {
			XmlInclude method = new XmlInclude(methodName, priority);
			classMethods.add(method);
			priority++;
		}
		testClass.setIncludedMethods(classMethods);
		testClasses.add(testClass);
	}
	public void addTestParameter(String name , String value) {
		
		testParameters.put(name, value);
	}
	public void addTest(String testName) {
		test = new XmlTest(suite);
		test.setName(testName);
		
		//Initially this will be blank
		testParameters = new HashMap<String, String>();
		testClasses = new ArrayList<XmlClass>();
		
		test.setParameters(testParameters);
		test.setClasses(testClasses);
	}
	public void createSuite(String Suitename, boolean parallelTests) {
		suite = new XmlSuite();
		suite.setName(Suitename);
		
		if(parallelTests) {
			suite.setParallel(ParallelMode.TESTS);
		}
		allSuites.add(suite);
	}
}
