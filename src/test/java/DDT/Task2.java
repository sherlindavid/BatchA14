package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Task2 { 
	
	 @DataProvider(name = "String")
	    public Object[][] sender() throws IOException {

	        FileInputStream fis = new FileInputStream("C:\\Users\\sheri\\OneDrive\\Desktop\\SELENIUM\\Task2.xlsx");
	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sh = wb.getSheet("Sheet1");

	        int rows = sh.getPhysicalNumberOfRows();
	        int col = sh.getRow(0).getPhysicalNumberOfCells();

	        Object[][] obj = new Object[rows][col];

	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < col; j++) {

	                obj[i][j] = sh.getRow(i).getCell(j).toString();
	            }
	        }

	        return obj;
	    }
@Test
public void printString(String str1, String str2) {
	
	print(str1);
	print(str2);
	
}
private void print(String str1) {
	
	
}

}
