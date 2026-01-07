package runner;

import java.io.*;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class TempJSONReader {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		JSONParser parser = new JSONParser();
		JSONObject json = (JSONObject) parser.parse(new FileReader(
				"C:\\Users\\Admin\\eclipse-workspace\\DataDrivenFrameworkV2\\src\\test\\resources\\projectJSONs\\testJSONData\\portfolioData.json"));

		System.out.println(json.get("testdata"));
		JSONArray testDataSet = (JSONArray) json.get("testData");
		for (int dataSetID = 0; dataSetID < testDataSet.size(); dataSetID++) {
			JSONObject testData = (JSONObject) testDataSet.get(dataSetID);
			String  dataFlag = (String) testData.get("flag");
			JSONArray dataSets = (JSONArray) testData.get("data");
			
			
//			dataSets.size();
			
			
//			System.out.println(testData.get("flag"));
//			System.out.println(testData.get("data"));
			
			
//			System.out.println("*************");
			
		}
	}
}
