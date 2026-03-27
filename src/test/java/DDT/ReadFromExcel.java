package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadFromExcel {
	@Test
	public void readExcel() throws EncryptedDocumentException, IOException {
		
//		path of excelsheet with filename and filepath at last 
		FileInputStream fis = new FileInputStream("C:\\Users\\sheri\\OneDrive\\Desktop\\SELENIUM\\Book1.xlsx");
		 
//		getting into file
		Workbook wb = WorkbookFactory.create(fis);
		
//		getting into sheet
		Sheet sh = wb.getSheet("Sheet1");
		
//		into cell
		String email1 = sh.getRow(0).getCell(0).toString();
		System.out.println(email1);
		String pwd1 = sh.getRow(0).getCell(1).toString();
		System.out.println(pwd1);
		String email2 = sh.getRow(1).getCell(0).toString();
		System.out.println(email2);
		String pwd2 = sh.getRow(1).getCell(1).toString();
		System.out.println(pwd2);
		String email3 = sh.getRow(2).getCell(0).toString();
		System.out.println(email3);
		String pwd3 = sh.getRow(2).getCell(1).toString();
		System.out.println(pwd3);
	}

}
