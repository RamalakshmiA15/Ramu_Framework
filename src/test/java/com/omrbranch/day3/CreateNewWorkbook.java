package com.omrbranch.day3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CreateNewWorkbook {
	
	public static void main(String[] args) throws IOException {
		File file = new File("C:\\Ramu\\eclipse_workspace\\FrameWorkClasses\\testData\\StudentData.xlsx");
		//creating new workbook
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ContactDetails");
		//Create new row
		Row row = sheet.createRow(3);
		Cell cell = row.createCell(0);
		FileOutputStream fileOutputStream = new FileOutputStream(file);
		workbook.write(fileOutputStream);
	}

}
