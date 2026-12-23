package com;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_data_write {

	public static void main(String args[]) throws IOException
	{
		FileInputStream excel_file_input = new FileInputStream("S:\\CJC\\Testing\\tb38_excel_demo.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(excel_file_input);
		
		XSSFSheet my_sheet = workbook.getSheetAt(0);
		
		int new_row = my_sheet.getLastRowNum() + 1;
		
		my_sheet.createRow(new_row);
		my_sheet.getRow(new_row).createCell(0).setCellValue("CJC");
		my_sheet.getRow(new_row).createCell(1).setCellValue("CJC@123");
		
		// saving data into file
		FileOutputStream excel_file_output = new FileOutputStream("S:\\CJC\\Testing\\tb38_excel_demo.xlsx");
		
		workbook.write(excel_file_output);
		
		System.out.println("data saved");
		
		
		// close 
		excel_file_output.close();
		workbook.close();
		excel_file_input.close();
	}
	
}
