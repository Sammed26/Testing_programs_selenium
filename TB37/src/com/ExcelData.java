package com;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelData {

    public static void main(String[] args) throws Exception {

        FileInputStream fis = new FileInputStream("Resources/TestData.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        XSSFSheet sheet = workbook.getSheet("Sheet1");

        // Create a new row
        int newRow = sheet.getLastRowNum() + 1;

        sheet.createRow(newRow);

        // Write data
        sheet.getRow(newRow).createCell(0).setCellValue("user2@gmail.com");
        sheet.getRow(newRow).createCell(1).setCellValue("pass456");

        // Write changes to file
        FileOutputStream fos = new FileOutputStream("Resources/TestData.xlsx");

        workbook.write(fos);

        // Close
        fos.close();
        workbook.close();
        fis.close();
    }
}