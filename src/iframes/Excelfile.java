package iframes;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excelfile {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream FIS =new FileInputStream("./data/vijayBook1.xlsx");
		Workbook wb =WorkbookFactory.create(FIS);
		
		 String Value = wb.getSheet("sheet1").getRow(1).getCell(1).getStringCellValue();
		 
		 System.out.println(Value);
		
	}
	
}
