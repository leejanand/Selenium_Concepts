package z_practice_test_cases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_002_Dynamic_Table_Ass {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		// 1) Find total number of Rows & Columns in the table with multiple table
		
		int Trows= driver.findElements(By.xpath("//table[@id=\"productTable\"]//tbody//tr")).size();
		
		int Tcols = driver.findElements(By.xpath("//table[@id=\"productTable\"]//th")).size();	
				
		int Totalpages = driver.findElements(By.xpath("//ul[@id=\"pagination\"]//li")).size();
		System.out.println(Totalpages);
				
		for (int i=1;i<=Totalpages;i++)
		{
			WebElement activepage = driver.findElement(By.xpath("//ul[@id=\"pagination\"]//li["+i+"]"));
			activepage.click();
			Thread.sleep(2000);
					
		for (int r=1;r<=Trows;r++)
		{
					
			String ID = driver.findElement(By.xpath("//table[@id=\"productTable\"]//tbody//tr["+r+"]//td[1]")).getText();
			String Name = driver.findElement(By.xpath("//table[@id=\"productTable\"]//tbody//tr["+r+"]//td[2]")).getText();
			String Price = driver.findElement(By.xpath("//table[@id=\"productTable\"]//tbody//tr["+r+"]//td[3]")).getText();
			WebElement checkbox = driver.findElement(By.xpath("//table[@id=\"productTable\"]//tbody//tr["+r+"]//td[4]//input[@type='checkbox']"));
			if(!checkbox.isSelected())
			{	
			checkbox.click();
			Thread.sleep(2000);
			System.out.println(ID+"\t"+Name+"\t"+Price);
			}
		}
		}
	}

}
