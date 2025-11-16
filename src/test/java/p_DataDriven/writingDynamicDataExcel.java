package p_DataDriven;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writingDynamicDataExcel {

	public static void main(String[] args) throws Exception {
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfiledynamic.xlsx");
		
		XSSFWorkbook workbook= new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("Dynamic_Data");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter how many rows");
		
		int noOfrows = sc.nextInt();
		
		System.out.println("Enter how many cells");
		
		int noOfcells = sc.nextInt();
		
		for(int r=0;r<=noOfrows;r++)
		{
		XSSFRow	currentrow = sheet.createRow(r);
				
			for(int c=0;c<noOfcells;c++)
			{
			XSSFCell cell =	currentrow.createCell(c);
			cell.setCellValue(sc.next());
			}
		}
		workbook.write(file);		
		workbook.close();
		file.close();
		System.out.println("File is created");
	}

}
