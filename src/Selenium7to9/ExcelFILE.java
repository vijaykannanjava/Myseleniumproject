package Selenium7to9;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.google.common.collect.Table.Cell;


public class ExcelFILE {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\Book1.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

//        Sheet sheet = wb.getSheet("Sheet1");
     //   Row row = sheet.getRow(1);
  //      Cell cell = row.getCell(1);

    //    String value = cell.getStringCellValue();
      //  System.out.println(value);

        String value = wb.getSheet("Sheet1")
                         .getRow(1)
                         .getCell(1)
                         .getStringCellValue();
        System.out.println(value);
    }
}
		
