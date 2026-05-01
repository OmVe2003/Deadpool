package com.demowebshop.utilitiestest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtilities {
	public String getDataFormProperties(String key) throws IOException {
		 FileInputStream fis = new FileInputStream("./src/main/resources/fetch.properties");
		 Properties pObj = new Properties();
		 pObj.load(fis);
		 String value = pObj.getProperty(key);
		 return value;
		
	}
	
	public String getDataFromExcel(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException {
		 FileInputStream fis = new FileInputStream("./src/test/resources/Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 String value = wb.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		 return value;
		
		
		
	}

}
