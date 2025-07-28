package videos39and40;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Program87 {
    @Test
    public void test_ExcelWriterDynamic() throws IOException {
     	XSSFWorkbook workbook = new XSSFWorkbook();
     	XSSFSheet sheet = workbook.createSheet("DynamicData");
     	
     	Scanner scanner = new Scanner(System.in);
     	
     	System.out.println("Enter No of Rows");
     	int trows = scanner.nextInt();
     	System.out.println("Enter No of cols");
     	int tcols = scanner.nextInt();
     	
     	for(int r=0;r<=trows;r++) {
     		XSSFRow row = sheet.createRow(r);
     		if(r==0) {
 				System.out.println("Enter the headings");
 			}
     		else {
     			System.out.println("Enter the Cell values of "+r+" row");
     		}
     		for(int c=0;c<tcols;c++) {
     			XSSFCell cell = row.createCell(c);
     			cell.setCellValue(scanner.next());
     			
     		}
     		
     	}
  	
        FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\ExcelWriterDynamic.xlsx");
     	workbook.write(fos);
     	System.out.println("Dynamic File is created");
     	
     	scanner.close();
     	workbook.close();
     	fos.close();

    }
   
}
