package p_DataDriven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writingDataFromExcel {

	public static void main(String[] args) throws Exception {
				
		XSSFWorkbook workbook= new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("Data");
		
		XSSFRow row1 = sheet.createRow(0);
		
		row1.createCell(0).setCellValue("ID");
		row1.createCell(1).setCellValue("Name");
		row1.createCell(2).setCellValue("Salary");
		
		XSSFRow row2 = sheet.createRow(1);
		
		row2.createCell(0).setCellValue("1001");
		row2.createCell(1).setCellValue("Raja");
		row2.createCell(2).setCellValue("20000");
		
		XSSFRow row3 = sheet.createRow(2);
		
		row3.createCell(0).setCellValue("1002");
		row3.createCell(1).setCellValue("Sunil");
		row3.createCell(2).setCellValue("10000");
		
		XSSFRow row4 = sheet.createRow(3);
		
		row4.createCell(0).setCellValue("1003");
		row4.createCell(1).setCellValue("Sanjay");
		row4.createCell(2).setCellValue("30000");
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx");
		workbook.write(file);
		
		workbook.close();
		file.close();
		
		System.out.println("File is created.......");

	}

}
