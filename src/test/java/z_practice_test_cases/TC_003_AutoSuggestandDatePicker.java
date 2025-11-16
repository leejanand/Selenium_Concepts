package z_practice_test_cases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC_003_AutoSuggestandDatePicker {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://dummy-tickets.com/");
		driver.manage().window().maximize();
		
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[normalize-space()='Both']")).click();
		
		WebElement From = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name=\"source[]\"])[4]")));
		From.sendKeys("Mum");
		WebElement Dest = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name=\"destination[]\"])[4]")));
		Dest.sendKeys("Dubai");
		WebElement City = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name=\"city[]\"])[2]")));
		City.sendKeys("Mum");
		
		List <WebElement> ftoptionlist = driver.findElements(By.xpath("//ul[@class=\"suggestions-list\"]//li//div[@class=\"suggestion-block\"]"));
		List <WebElement> Cityoptionlist = driver.findElements(By.xpath("//ul[@class=\"suggestions-cities-list\"]//li//div[@class=\"suggestion-block\"]"));
		
		for(int i=0;i<ftoptionlist.size();i++)
		{
			//System.out.println(ftoptionlist.get(i).getText());
			
			if(ftoptionlist.get(i).getText().contains("Chhatrapati Shivaji"))
			{
				ftoptionlist.get(i).click();
				break;
			}
			
		}
			
		for(int i=0;i<ftoptionlist.size();i++)
		{
			if(ftoptionlist.get(i).getText().contains("Dubai"))
			{
				ftoptionlist.get(i).click();
				break;
			}	
		}
		for(int i=0;i<Cityoptionlist.size();i++)
		{
			if(Cityoptionlist.get(i).getText().contains("Mumbai"))
			{
				Cityoptionlist.get(i).click();
				break;
			}
		}
	}
}
	

