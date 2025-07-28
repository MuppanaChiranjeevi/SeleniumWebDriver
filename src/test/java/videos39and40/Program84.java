package videos39and40;





import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Program84 {
	/*
	 * Selenium itself doesn't have built-in support for reading or writing Excel files, 
	 * so we need to use third party library called Apache POI
	 * Apache POI is a popular library in the Java ecosystem for reading and writing Excel files (both .xls and .xlsx formats).
	 * Apache POI - the Java API for Microsoft Documents 
	 * FileInputStream  --> Reading a file
	 * FileOutputStream  --> Writing to a file
	 * 
	 * apache.poi classes
	 * XSSFWorkbook
	 * XSSFSheet
	 * XSSFRow
	 * XSSFCell
	 * 
	 * ExcelFile --> Workbook --> Sheet --> Row --> Cell
	 * 
	 */
    @Test
    public void test_ExcelReader() throws IOException {
    	
    	FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\BookData.xlsx");
 	 
    	XSSFWorkbook workbook = new XSSFWorkbook(file);
    	
    	XSSFSheet sheet = workbook.getSheet("Sheet1");  //sheet name
    //	XSSFSheet sheet = workbook.getSheetAt(0);  //index --> Get the first sheet
    	
    	int totalRows = sheet.getLastRowNum()+1;  // rows count starts with 0
    	System.out.println(totalRows);
    	
    	int totalCells = sheet.getRow(1).getLastCellNum(); // cells count starts with 1
    	System.out.println(totalCells);
    	
    	for(int r=0;r<totalRows;r++) {
    		XSSFRow curRow = sheet.getRow(r);
    		for(int c=0;c<totalCells;c++) {
    			XSSFCell cell = curRow.getCell(c);
    			System.out.print(cell.toString()+"\t");
    		}
    		System.out.println();
    	}
    	 workbook.close();
    	 file.close();
    }
   
}
