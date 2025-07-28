package videos39and40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Program86 {
    @Test
    public void test_ExcelWriter() throws IOException {
     	XSSFWorkbook workbook = new XSSFWorkbook();
     	XSSFSheet sheet = workbook.createSheet("Data");
     	
     	XSSFRow Row1 = sheet.createRow(0);
     	Row1.createCell(0).setCellValue("Java");
     	Row1.createCell(1).setCellValue(22);
     	Row1.createCell(2).setCellValue("Automation");
     	
     	XSSFRow Row2 = sheet.createRow(1);
     	Row2.createCell(0).setCellValue("Python");
     	Row2.createCell(1).setCellValue(3);
     	Row2.createCell(2).setCellValue("Dev");
     	
     	XSSFRow Row3 = sheet.createRow(2);
     	Row3.createCell(0).setCellValue("C Sharp");
     	Row3.createCell(1).setCellValue(5);
     	Row3.createCell(2).setCellValue("Automation");
     	
        FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\ExcelWriter.xlsx");
     	workbook.write(fos);
     	System.out.println("File is created");
     	
     	workbook.close();
     	fos.close();

    }
   
}
