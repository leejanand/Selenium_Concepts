package a_Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;


public class B01_CSSSelectorDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		// tagname#ID
		// tagname.classname
		// tagname[attribute="value"]
		// tagname.classname[attribute="value]
		
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-shirt");
		//driver.findElement(By.cssSelector(".search-box-button")).click();
		//driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("T-shirt");
		driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("T-shirt");
		
		
		
		
		
		
	}

}
