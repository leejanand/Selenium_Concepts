package g_Handling_WebTables;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.w3c.dom.Text;

public class B21_Dynamic_Pagination_Table {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.ecomdeveloper.com/demo/admin/index.php");
		driver.manage().window().maximize();
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement txtusername = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='input-username']")));
		txtusername.sendKeys("demoadmin");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("demopass");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//a[@class='parent collapsed'][normalize-space()='Customers']")).click();
		driver.findElement(By.xpath("//ul[@id='collapse9']//a[contains(text(),'Customers')]")).click();
		
		
		
    		String text = driver.findElement(By.xpath("//div[@class='col-sm-6 text-right']")).getText();   		
    		int totalpages = Integer.parseInt(text.substring(text.indexOf("(")+1,text.indexOf("Pages")-1));
    		System.out.println(totalpages);
    		
    		//repeating pages
    		for(int p=1;p<=totalpages;p++)
    		{
    			if(p>1)
    			{
    			WebElement activepage = driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]"));
    			activepage.click();
    			Thread.sleep(3000);
    			}
    		
    		// Reading Data from the page
    		
    		int noofrows = driver.findElements(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody//tr")).size();
    		
    		System.out.println(noofrows);
    		
    		for (int r=1;r<=noofrows;r++)
    		{
    			String CustomerName = driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody//tr["+r+"]//td[2]")).getText();
    			String Email = driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody//tr["+r+"]//td[3]")).getText();
    			String Status = driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody//tr["+r+"]//td[5]")).getText();
    			System.out.println(CustomerName+"\t"+Email+"\t"+Status);
    		}
    		}
        }  
		
	}


