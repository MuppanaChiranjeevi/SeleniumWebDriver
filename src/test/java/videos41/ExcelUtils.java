package videos41;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;
	
	public static int getRowCount(String filePath, String sheetName) throws IOException {
		fi = new FileInputStream(filePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetName);
		int rowCount = ws.getLastRowNum(); // Actual data rows (excluding header) // Skips header
		wb.close();
		fi.close();
		return rowCount;
		
	}
	public static int getColCount(String filePath, String sheetName, int rowNum) throws IOException {
		fi = new FileInputStream(filePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetName);
		row = ws.getRow(rowNum);
		int cellCount = row.getLastCellNum(); // cell count start with 1
		wb.close();
		fi.close();
		return cellCount;
		
	}
	public static String getCellData(String filePath, String sheetName, int rowNum, int cellNum) throws IOException {
		fi = new FileInputStream(filePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetName);
		row = ws.getRow(rowNum);
		cell = row.getCell(cellNum);
		String data;
		try{
			//data = cell.toString();
			DataFormatter dataFormatter = new DataFormatter();
			data = dataFormatter.formatCellValue(cell); // returns the formatted value of a cell as String regardless of the cell type
			
		}
		catch(Exception e) {
			data ="";
		}
		
		wb.close();
		fi.close();
		return data;
		
	}
	
	public static void setCellData(String filePath, String sheetName, int rowNum, int cellNum, String data) throws IOException {
		fi = new FileInputStream(filePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetName);
		row = ws.getRow(rowNum);
		
		
		cell = row.createCell(cellNum);
		cell.setCellValue(data);
		fo = new FileOutputStream(filePath);
		wb.write(fo);

		fo.close();
		wb.close();
		fi.close();
		
	}
	
	public static void fillGreenColor(String filePath, String sheetName, int rowNum, int cellNum) throws IOException {
		fi = new FileInputStream(filePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetName);
		row = ws.getRow(rowNum);
		cell = row.getCell(cellNum);
		style = wb.createCellStyle();
		
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);

		fo = new FileOutputStream(filePath);
		wb.write(fo);
		fo.close();
		wb.close();
		fi.close();
		
	}
	public static void fillRedColor(String filePath, String sheetName, int rowNum, int cellNum) throws IOException {
		fi = new FileInputStream(filePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetName);
		row = ws.getRow(rowNum);
		cell = row.getCell(cellNum);
		style = wb.createCellStyle();
		
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);

		fo = new FileOutputStream(filePath);
		wb.write(fo);
		fo.close();
		wb.close();
		fi.close();
		
	}
	
	
}
