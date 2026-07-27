package com.omrbranch.day2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAllDataFromExcel {
	public static void main(String[] args) throws IOException {
		File file = new File("C:\\Ramu\\eclipse_workspace\\FrameWorkClasses\\testData\\sampleData.xlsx");
		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		Sheet sheet = workbook.getSheet("Data");
		System.out.println("Number of rows present in the sheet"+sheet.getPhysicalNumberOfRows());
		Row row = sheet.getRow(1);
		System.out.println("Number of Rows present in the sheet"+row.getPhysicalNumberOfCells());
		
		
		//printing all the data
		
		for(int i=0;i<sheet.getPhysicalNumberOfRows();i++) {
			Row rows = sheet.getRow(i);
			for(int j=0; j<rows.getPhysicalNumberOfCells(); j++) {
				
				Cell cell = rows.getCell(j);
				DataFormatter dataFormatter = new DataFormatter();
				System.out.print(dataFormatter.formatCellValue(cell)+" ");
				
				
			}
			System.out.println();
		}
	}

}
