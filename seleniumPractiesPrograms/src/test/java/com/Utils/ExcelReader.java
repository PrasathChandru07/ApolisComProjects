package com.Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public static String getData(String filePath, String sheetName, int row, int column) throws Exception {

		FileInputStream fis = new FileInputStream(filePath);

		XSSFWorkbook workbook = new XSSFWorkbook(fis);

		XSSFSheet sheet = workbook.getSheet(sheetName);

		String data = sheet.getRow(row).getCell(column).getStringCellValue();

		workbook.close();
		fis.close();
		return data;

	}

}
