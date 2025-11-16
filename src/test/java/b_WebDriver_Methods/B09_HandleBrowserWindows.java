package b_WebDriver_Methods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class B09_HandleBrowserWindows {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://opensource-demo.orangehrmlive.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
				
		Set<String> WindowIDs = driver.getWindowHandles();
		//Approach 1
		
		/*
		 * List<String> WindowList = new ArrayList(WindowIDs); 
		 * String parentID = WindowList.get(0); 
		 * String childID = WindowList.get(1);
		 * driver.switchTo().window(childID); 
		 * System.out.println(driver.getTitle());
		 * driver.switchTo().window(parentID);
		 * System.out.println(driver.getTitle());
		 */
		
		//Approach 2
		
		for(String windId:WindowIDs)
		{
			String title = driver.switchTo().window(windId).getTitle();
			if(title.equals("OrangeHRM"))
			{
				System.out.println(driver.getCurrentUrl());
				driver.switchTo().window(title);
			}
		}
	}

}
