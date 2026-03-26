package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	
	public ExcelUtils(String filpath,String sheetName) throws IOException {
		FileInputStream fis = new FileInputStream(filpath);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);	
	}
	
	public int getRowCount() {
		int row_count = sheet.getLastRowNum(); //getLastRowNum() is used instead of getPhysicalNoOfRows()
		return row_count;
	}
	
	public int getColumnCount() {
		int column_count = sheet.getRow(0).getPhysicalNumberOfCells();
		return column_count;
	}
	
	
	public String getCellData(int row,int column) {
		DataFormatter formatter = new DataFormatter(); //it directly formats the data in the cell weather it is string/integer
		String cell_data = formatter.formatCellValue(sheet.getRow(row).getCell(column));
		return cell_data;
	}
	
	public void closeWorkbook() throws IOException {
		workbook.close();
	}
	
}
