package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	  public static String getExcelData(String sheetName, int row, int cell) {

	        try (FileInputStream fis = new FileInputStream("C:\\Users\\MayuriGhugal\\eclipse-workspace\\icedq\\src\\test\\resources\\Mayuri Ghugal-DATA.xlsx");
	             Workbook wb = new XSSFWorkbook(fis)) {

	            Sheet sheet = wb.getSheet(sheetName);
	            Row r = sheet.getRow(row);
	            Cell c = r.getCell(cell);

	            DataFormatter formatter = new DataFormatter(); 
	            return formatter.formatCellValue(c);
	           //return c.toString();

	        } catch (IOException e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
}
