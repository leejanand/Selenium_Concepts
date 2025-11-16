package p_DataDriven;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataSpecificRowandCell {

	public static void main(String[] args) throws Exception {
	
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfilesRandom.xlsx");
		
		XSSFWorkbook workbook= new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("Data");
		
		XSSFRow row = sheet.createRow(3);
		
		XSSFCell cell = row.createCell(4);
		
		cell.setCellValue("WELCOME");
		
		workbook.write(file);		
		workbook.close();
		file.close();
		System.out.println("File is created");
		

	}

}
