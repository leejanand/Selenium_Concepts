package z_practice_test_cases;

import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TC_001 {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://blazedemo.com");
		driver.manage().window().maximize();
		
		WebElement departure = driver.findElement(By.xpath("//select[@name=\"fromPort\"]"));
		
		Select departdropdwn = new Select(departure);
		departdropdwn.selectByValue("Mexico City");
				
		WebElement destination = driver.findElement(By.xpath("//select[@name=\"toPort\"]"));
		
		Select destdropdwn = new Select(destination);
		destdropdwn.selectByValue("Dublin");
		
		driver.findElement(By.xpath("//input[@value=\"Find Flights\"]")).click();
		
		int Trows= driver.findElements(By.xpath("//table[@class=\"table\"]//tr")).size();
		
		int Tcols = driver.findElements(By.xpath("//table[@class=\"table\"]//tr")).size();	
		
	
		for(int r=1;r<Trows;r++)
		{
				
			String fprice = driver.findElement(By.xpath("//table[@class=\"table\"]//tr["+r+"]//td[6]")).getText(); 
		
			// Convert String to array
		
			String strArr[] = fprice.split(",");
			System.out.print("Sorted array: " + Arrays.toString(strArr));
		}
			//Arrays.sort(strArr);
	        //System.out.print("Sorted array: " + Arrays.toString(strArr));
		}
	        
			}   
		
		
		
		
	        // Print sorted array
	        //System.out.println("Sorted array: " + Arrays.toString(strArr));
	        
	        
			/*
			 * if(strArr.equals())) { List<WebElement> chooseflights =
			 * driver.findElements(By.xpath("//input[@value=\"Choose This Flight\"]"));
			 * System.out.println("Number of options:" +chooseflights.size()); }
			 */
		
		
		
		
		
	


