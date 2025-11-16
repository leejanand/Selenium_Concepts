package h_Date_Pickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class B22_Datepicker_1 {
	
	static void selectFutureDate(WebDriver driver, String Year, String Month, String Date)
	{
		//Select Month & Year & Date
		while(true)
		{
			String CurrentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String CurrentYear  = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(CurrentMonth.equals(Month) && CurrentYear.equals(Year))
			{
				break;
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //Next
		}
		// Select the date
				List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
				
				for(WebElement dt:allDates)
				{
					if(dt.getText().equals(Date))
					{
						dt.click();
						break;
					}
				}
		
	}
	
	static void selectPastDate(WebDriver driver, String Year, String Month, String Date)
	{
		//Select Month & Year & Date
		while(true)
		{
			String CurrentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String CurrentYear  = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(CurrentMonth.equals(Month) && CurrentYear.equals(Year))
			{
				break;
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); // Previous
		}
		// Select the date
				List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
				
				for(WebElement dt:allDates)
				{
					if(dt.getText().equals(Date))
					{
						dt.click();
						break;
					}
				}
		
	}
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker");
		driver.manage().window().maximize();
			
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='datepicker']")).click(); // open the date picker
		
		//selectFutureDate(driver,"2025","May","20");
		selectPastDate(driver,"2023","May","20");
	
		
		
		
		
		
	}

}
