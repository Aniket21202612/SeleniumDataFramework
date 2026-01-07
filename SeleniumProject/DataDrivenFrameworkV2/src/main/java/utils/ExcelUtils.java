package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	public XSSFWorkbook workbook = null;
	public FileInputStream fis = null;
	public XSSFSheet sheet = null;
	public XSSFRow row = null;
	public XSSFCell cell = null;

	public ExcelUtils(String filePath) {
		try {
			fis = new FileInputStream(filePath);
			workbook = new XSSFWorkbook(fis);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	
	
	

	// Get Total Colums
	public int getColumnCount(String sheetName) {
//		XSSFWorkbook workbook =  new XSSFWorkbook();
		int sheetIndex = workbook.getSheetIndex(sheetName);
//		System.out.println(sheetIndex);

		if (sheetIndex == -1) {
			return 0;
		} else {
			sheet = workbook.getSheetAt(sheetIndex);
			row = sheet.getRow(0);
			return row.getLastCellNum();
		}
	}
	
	public String getCellData(String sheetName, int colNumber, int rowNumber) {
		int sheetIndex = workbook.getSheetIndex(sheetName);

		if (sheetIndex == -1) {
			return "";
		}
		if (rowNumber <= 0) {
			return "";
		}
		if(colNumber < 0) {
			return "";
		}

		sheet = workbook.getSheetAt(sheetIndex);
		row = sheet.getRow(0);
	

		row = sheet.getRow(rowNumber - 1);
		if (row == null) {
			return "";
		}
		cell = row.getCell(colNumber);
		if (cell == null) {
			return "";
		}
		if (cell.getCellType() == CellType.STRING) {
			cell.getStringCellValue();

		} else if (cell.getCellType() == CellType.NUMERIC || cell.getCellType() == CellType.FORMULA) {
			String cellText = String.valueOf(cell.getNumericCellValue());
			return cellText;
		}else if (cell.getCellType() == CellType.BLANK) {
			return "";
		}else {
			return String.valueOf(cell.getBooleanCellValue());
		}

		return "test";
	}
	// get Cell data

	public String getCellData(String sheetName, String colName, int rowNumber) {
		int sheetIndex = workbook.getSheetIndex(sheetName);

		if (sheetIndex == -1) {
			return "";
		}
		if (rowNumber <= 0) {
			return "";
		}

		sheet = workbook.getSheetAt(sheetIndex);
		row = sheet.getRow(0);
		int colum_Num = -1;

		for (int i = 0; i < row.getLastCellNum(); i++) {
			if (row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {

			}
		}

		if (colum_Num == -1) {
			return "";
		}

		row = sheet.getRow(rowNumber - 1);
		if (row == null) {
			return "";
		}
		cell = row.getCell(colum_Num);
		if (cell == null) {
			return "";
		}
		if (cell.getCellType() == CellType.STRING) {
			cell.getStringCellValue();

		} else if (cell.getCellType() == CellType.NUMERIC || cell.getCellType() == CellType.FORMULA) {
			String cellText = String.valueOf(cell.getNumericCellValue());
			return cellText;
		}else if (cell.getCellType() == CellType.BLANK) {
			return "";
		}else {
			return String.valueOf(cell.getBooleanCellValue());
		}

		return "test";
	}
	// Get Column Data
	// Get Row Data

	// Get Row count
	public int getRowCount(String sheetName) {
//		XSSFWorkbook workbook =  new XSSFWorkbook();
		int sheetIndex = workbook.getSheetIndex(sheetName);
//		System.out.println(sheetIndex);

		if (sheetIndex == -1) {
			return 0;
		} else {
			sheet = workbook.getSheetAt(sheetIndex);
//			System.out.println( sheet.getLastRowNum());
			return sheet.getLastRowNum() + 1;

		}
	}

}
