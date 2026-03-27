package DDT;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Task1 {
	 @DataProvider(name = "PrintNum")
	    public Object[][] sender() throws IOException {

	        FileInputStream fis = new FileInputStream("C:\\Users\\sheri\\OneDrive\\Desktop\\SELENIUM\\Task.xlsx");
	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sh = wb.getSheet("Sheet1");
	        

	        int rows = sh.getPhysicalNumberOfRows();
	        int col = sh.getRow(0).getPhysicalNumberOfCells();

	        Object[][] obj = new Object[rows][col];

	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < col; j++) {

	                obj[i][j] = (int) sh.getRow(i).getCell(j).getNumericCellValue();
	            }
	        }

	        return obj;
	    }

	    @Test(dataProvider = "PrintNum")
	    public void checkNumber(int num1, int num2) {

	        printResult(num1);
	        printResult(num2);
	    }

	    public void printResult(int num) {

	        if (num % 2 == 0) {
	            System.out.println(num + " is Even");
	        } else {
	            System.out.println(num + " is Odd");
	        }
	        
	        boolean isPrime = true;

	        if(num <= 1){
	            isPrime = false;
	        }

	        for(int i = 2; i <= num/2; i++){
	            if(num % i == 0){
	                isPrime = false;
	                break;
	            }
	        }

	        if(isPrime){
	            System.out.println(num + " is Prime Number");
	        }
	    
	    }
}