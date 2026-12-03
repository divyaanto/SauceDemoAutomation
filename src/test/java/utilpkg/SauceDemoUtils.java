package utilpkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class SauceDemoUtils {
	 public static Object[][] getTestData(String filePath, String sheetName)
	            throws IOException {
	        FileInputStream fis = new FileInputStream(filePath);
	        XSSFWorkbook wb = new XSSFWorkbook(fis);
	        XSSFSheet sheet = wb.getSheet(sheetName);

	        int rows = sheet.getLastRowNum(); // excluding header
	        int cols = sheet.getRow(0).getLastCellNum();//header row coloumn number

	        Object[][] data = new Object[rows][cols]; // create a 2D object array
	        DataFormatter formatter = new DataFormatter();//convert values into string 

	        for (int i = 1; i <= rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                data[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
	            }
	        }

	        wb.close();//workbook
	        fis.close();//fileinputstream

	        return data;}
	    }

