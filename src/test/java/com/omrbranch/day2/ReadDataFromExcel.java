package com.omrbranch.day2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcel {
	
	public static void main(String[] args) throws IOException {
		
		File file = new File("C:\\Ramu\\eclipse_workspace\\FrameWorkClasses\\testData\\sampleData.xlsx");
		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		Sheet sheet = workbook.getSheet("Data");
		Row row = sheet.getRow(2);
		Cell cell = row.getCell(1);
		System.out.println(cell);
		
		
		
	}

}
