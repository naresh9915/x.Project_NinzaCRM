package org.ninzacrm.genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * This class is used to read data from external resource files
 * 
 * @author Naresh
 */
public class FileUtility {
	/**
	 * this method is used to fetch data from properties file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
public  String readDataFromPropertiesFile(String key) throws IOException {
	//create object for fileinputstream class
	FileInputStream fis= new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Basic_Selenium\\src\\test\\resources\\testdata.properties");
	//create object for Properties class
	Properties prop = new Properties();
	//load the data into the script
	prop.load(fis);
	//fetch data from properties file using key
	String value = prop.getProperty(key);
	//returning value
	return value;
}
/**
 * this method is used to fetch data from excel
 * @param SheetName
 * @param RowNum
 * @param CellNum
 * @return
 * @throws IOException
 */

public String readDataFromExcelFile(String SheetName,int RowNum,int CellNum) throws IOException {
	    //create object for fileinputstream class
		FileInputStream fis= new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Basic_Selenium\\src\\test\\resources\\testdata.xlsx");
		
		//open data from excel
		Workbook wb = WorkbookFactory.create(fis);
		
		//fetch data from excel
		String value = wb.getSheet(SheetName).getRow(RowNum).getCell(CellNum).getStringCellValue();
		return value;
	
}

public Object[][] readDataFromMultipleExcelFile(String SheetName) throws EncryptedDocumentException, IOException {
FileInputStream fis = new FileInputStream("./src/test/resources/testdata.xlsx");
Workbook wb = WorkbookFactory.create(fis);
Sheet sheet = wb.getSheet("Sheet2");
int lastrowcount = sheet.getLastRowNum();
int lastcellcount = sheet.getRow(0).getLastCellNum();
Object[][] objarr=new Object[lastrowcount][lastcellcount];
for(int i =1;i<=lastrowcount;i++) {
	Row row = sheet.getRow(i);
	for(int j =0;j<lastcellcount;j++) {
		 objarr[i-1][j]=row.getCell(j).getStringCellValue();
	}
}
return objarr;	
}             
}














