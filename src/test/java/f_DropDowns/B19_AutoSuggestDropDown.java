package f_DropDowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class B19_AutoSuggestDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.co.in/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("selenium");
		
		List <WebElement> optionlist = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		
		for(int i=0;i<optionlist.size();i++)
		{
			System.out.println(optionlist.get(i).getText());
			
			if(optionlist.get(i).getText().equals("selenium"))
			{
				optionlist.get(i).click();
				break;
			}
		}
	}

}
