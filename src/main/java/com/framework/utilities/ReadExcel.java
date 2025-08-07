package com.framework.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadExcel {

	public static String[][] readExcelData(String filename, String sheetname) {
		String[][] data = null;
		try {

			FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//TestData//" + filename);
			XSSFWorkbook wb = new XSSFWorkbook(fis);
			XSSFSheet sh = wb.getSheet(sheetname);

			int totalRows = sh.getPhysicalNumberOfRows();
			int totalCols = sh.getRow(0).getPhysicalNumberOfCells();
			data = new String[totalRows - 1][totalCols];
			for (int r = 1; r < totalRows; r++) {
				for (int c = 0; c < totalCols; c++) {
					data[r - 1][c] = sh.getRow(r).getCell(c).getStringCellValue();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}
}
/*
 Note: getPhysicalNumberOfRows() returns the number of non-empty rows sometimes, If any row is formatted or any operations  
 is done in any of the rows to fix this issue delete sheet and create new sheet
*/