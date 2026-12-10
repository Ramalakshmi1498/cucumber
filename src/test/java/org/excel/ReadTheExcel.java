
package org.excel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import in.example.BaseClass;

public class ReadTheExcel extends BaseClass{
	public static void main(String[]args) throws IOException {
//To get all data from excel
		File f =new File(System.getProperty("user.dir")+"\\target\\mavenpro.xlsx");
		FileInputStream fis= new FileInputStream(f);
		Workbook w = new XSSFWorkbook(fis);
		Sheet sheet =w.getSheet("sheet1");
		for(int i=0; i<sheet.getPhysicalNumberOfRows();i++) {
			Row row = sheet.getRow(i);
		for (int j= 0;j<row.getPhysicalNumberOfCells();j++) {
			Cell cell = row.getCell(j);
			System.out.println(cell);
			
		}
		}
//		Row row =sheet.getRow(2);
//		Cell cell =row.getCell(1);
//		System.out.println(cell);
	//	String data = readExceldata("mavenpro", "sheet1", 1, 0);
		//System.out.println(data);
		//CreateSheetRowCell("excel1","sheet1" , 0, 0, "sathya");
		//CreateCell("excel1", "sheet1", 0, 1, "uma");
		
		
		
		
		
	}

}
