package f_DropDowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class B16_Select_DropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		// 1) selectByVisibleText
		// 2) selectByIndex(
		// 3) selectbyvalue
		
		WebElement Countryele = driver.findElement(By.xpath("//select[@id='country']"));
		
		Select drpdwnCountry = new Select(Countryele);
		//drpdwnCountry.selectByVisibleText("United States");
		//drpdwnCountry.selectByIndex(2);
		//drpdwnCountry.selectByValue("canada");
		
		List<WebElement> Options = drpdwnCountry.getOptions();
		System.out.println(Options.size());
		
		//4) Printing all the options
		
		/*
		 * for (int i=0;i<Options.size();i++)
		 *  {
		 * System.out.println(Options.get(i).getText());
		 * }
		 */
		for(WebElement option:Options)
		{
			System.out.println(option.getText());;
		}
		
	}

}
