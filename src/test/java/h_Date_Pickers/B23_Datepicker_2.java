package h_Date_Pickers;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class B23_Datepicker_2 {
	
	
	// User defined method for converting month from string to ---> Month object 
	static Month convertMonth(String month)
	{
		HashMap<String, Month> monthMap = new HashMap<String, Month>(); 
		
		monthMap.put("Jan", Month.JANUARY);
		monthMap.put("Feb", Month.FEBRUARY);
		monthMap.put("Mar", Month.MARCH);
		monthMap.put("Apr", Month.APRIL);
		monthMap.put("May", Month.MAY);
		monthMap.put("Jun", Month.JUNE);
		monthMap.put("Jul", Month.JULY);
		monthMap.put("Aug", Month.AUGUST);
		monthMap.put("Sep", Month.SEPTEMBER);
		monthMap.put("Oct", Month.OCTOBER);
		monthMap.put("Nov", Month.NOVEMBER);
		monthMap.put("Dec", Month.DECEMBER);
		
		Month vmonth = monthMap.get(month);
		
		if(vmonth == null)
		{
			System.out.println("Invalid Month");
		}
		
		return vmonth;
	}
	
	static void selectDate(WebDriver driver, String requiredYear, String requiredMonth, String requiredDate)
	{
		
		// Select Year
		
		WebElement YearDropdown = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select selectyear = new Select(YearDropdown);
		selectyear.selectByVisibleText(requiredYear);
		
		// Select Month
		
		//while(true)
		//{
			//String displayMonth = driver.findElement(By.xpath("//select[@aria-label='Select month']")).getText();
			
			WebElement MonthDropdown = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
			Select selectmonth = new Select(MonthDropdown);
			selectmonth.selectByVisibleText(requiredMonth);
			
			
			// Convert required month & display month into Month Objects
			
			//Month expectedMonth = convertMonth(requiredMonth);
			//Month currentMonth  = convertMonth(displayMonth);
			
			// Compare
			
			/*
			 * int result = expectedMonth.compareTo(currentMonth);
			 * 
			 * if(result<0) // Past 
			 * {
			 * driver.findElement(By.xpath("//a[@title='Prev']")).click(); 
			 * } 
			 * else if (result>0) 
			 * // Future 
			 * { driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); 
			 * } 
			 * else
			 * { 
			 * break;
			 *  }
			 */
		//}
		// Select the date
		List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
		
		for(WebElement dt:allDates)
		{
			if(dt.getText().equals(requiredDate))
			{
				dt.click();
				break;
			}
		}
	}
	
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		
		selectDate(driver,"2021","Mar","16");
	}

}
