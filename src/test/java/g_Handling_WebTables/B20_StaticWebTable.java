package g_Handling_WebTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class B20_StaticWebTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		// 1) Find total number of Rows & Columns in the table with multiple table
		
		int Trows= driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr")).size();
		
		int Tcols = driver.findElements(By.xpath("//table[@name=\"BookTable\"]//th")).size();	
		
		System.out.println("No of rows " +Trows);		
		
		System.out.println("No of columns " +Tcols);
		
		// 2) Find total number of rows & columns in the table with single table
		
		int rows = driver.findElements(By.tagName("tr")).size();
		
		int cols = driver.findElements(By.tagName("th")).size();
		
		System.out.println("No of rows " +rows);
		
		System.out.println("No of columns " +cols);
		
		// 3) Read data from fifth row third column
		
		String Subject = driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[5]//td[3]")).getText();
		System.out.println("Book name subject "+Subject);
		
		// 4) Read data from all the rows and columns
		
		System.out.println("Bookname"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		
		for(int r=2;r<=Trows;r++)
		{
			for(int c=1;c<=Tcols;c++)
			{
				// Pass the variable as parameter in xpath using syntax "+c+"
				String value = driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td["+c+"]")).getText(); 
				System.out.print(value+"\t");// add one tab space after value
			}
			System.out.println();
		}
		
		// 5) Print book names whose author is mukesh
		
		for(int r=2;r<=Trows;r++)
		{
			String author = driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td[2]")).getText(); 
			//System.out.print(author+"\t");
			if(author.equals("Mukesh"))
			{
			  String booknames = driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td[1]")).getText(); 
			  System.out.println(booknames+"\t"+author);
			}
				
			}
		
		// 6) FInd total price of all the books
		
		int total =0;
		for(int r=2;r<=Trows;r++)
		{
			String price = driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td[4]")).getText(); 
			total = total+Integer.parseInt(price);
			
		}
		System.out.println("Total prices of the books "+total);
		}
	}

