package com;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_Sheet_Operations {

	public static void main(String args[]) throws IOException
	{
		FileInputStream excel_file = new FileInputStream("S:\\CJC\\Testing\\tb38_excel_demo.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(excel_file);
		
		XSSFSheet my_sheet = workbook.getSheetAt(0);
		
		XSSFRow first_row = my_sheet.getRow(1);
		
		XSSFCell first_username = first_row.getCell(0);
		System.out.println("first username = " + first_username.getStringCellValue());
		
		XSSFCell first_password = first_row.getCell(1);
		System.out.println("first username = " + first_password.getStringCellValue());
		
		System.out.println("printing all data");
		int total_rows = my_sheet.getLastRowNum() + 1;
		System.out.println("total rows = " + total_rows);
		for(int i = 0; i<total_rows; i++)
		{
			System.out.print(my_sheet.getRow(i).getCell(0).getStringCellValue() + "  ");
			System.out.print(my_sheet.getRow(i).getCell(1).getStringCellValue());
			System.out.println();
		}
		
		workbook.close();
		excel_file.close();
	}
	
}
